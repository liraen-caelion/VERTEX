                rs.getString("proveedor_empresa")
        );

        String tipo = rs.getString("tipo");
        Prenda p;

        if (tipo.equals(Polera.TIPO)) {
            p = new Polera(nombre, marca, color, talla, precioBase, fecha.toLocalDate(), estado,
                    proveedor, rs.getString("manga"), rs.getString("material"));
        } else if (tipo.equals(Pantalon.TIPO)) {
            p = new Pantalon(nombre, marca, color, talla, precioBase, fecha.toLocalDate(), estado,
                    proveedor, rs.getString("corte"), rs.getString("cintura"));
        } else if (tipo.equals(ShortPrenda.TIPO)) {
            p = new ShortPrenda(nombre, marca, color, talla, precioBase, fecha.toLocalDate(), estado,
                    proveedor, rs.getString("corte"), rs.getString("largo"));
        } else if (tipo.equals(Poleron.TIPO)) {
            p = new Poleron(nombre, marca, color, talla, precioBase, fecha.toLocalDate(), estado,
                    proveedor, rs.getString("diseno"), rs.getString("bolsillo"));
        } else if (tipo.equals(Chaqueta.TIPO)) {
            p = new Chaqueta(nombre, marca, color, talla, precioBase, fecha.toLocalDate(), estado,
                    proveedor, rs.getString("cierre"), rs.getBoolean("impermeable"));
        } else {
            throw new SQLException("Tipo de prenda no reconocido: " + tipo);
        }

        p.asignarCodigo(codigo);
        return p;
    }

    private String generarCodigo() throws SQLException {
        String sql = "SELECT COALESCE(MAX(CAST(SUBSTRING(codigo,5) AS UNSIGNED)),0) + 1 AS siguiente FROM prenda";
        PreparedStatement ps = coneLocal.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        rs.next();
        int siguiente = rs.getInt("siguiente");

        if (siguiente > MAX_CODIGO) {
            throw new ReglaNegocioException("Se agotaron los códigos disponibles (ROP-9999)");
        }
        return String.format("ROP-%04d", siguiente);
    }

    private void validarReglas(Prenda p, String codigoExcluido) throws SQLException {
        if (p.getEstado() != Estado.ultimo()
                && contarActivasPorTipo(p.getTipo(), codigoExcluido) >= CAPACIDAD_POR_TIPO) {
            throw new ReglaNegocioException("No se puede guardar: ya hay " + CAPACIDAD_POR_TIPO
                    + " prendas de tipo " + p.getTipo() + " en estado Disponible o Reservado "
                    + "(capacidad máxima por tipo, sin contar las vendidas)");
        }

        if (contarPorProveedor(p.getProveedor().getRut(), codigoExcluido) >= MAX_PRENDAS_POR_PROVEEDOR) {
            throw new ReglaNegocioException("No se puede guardar: el proveedor "
                    + p.getProveedor().getEmpresa() + " ya tiene " + MAX_PRENDAS_POR_PROVEEDOR
                    + " prendas registradas (máximo permitido por proveedor)");
        }
    }

    private int contarActivasPorTipo(String tipo, String codigoExcluido) throws SQLException {
        String sql = "SELECT COUNT(*) AS cantidad FROM prenda WHERE tipo=? AND estado<>?";
        if (codigoExcluido != null) {
            sql += " AND codigo<>?";
        }
        PreparedStatement ps = coneLocal.prepareStatement(sql);
        ps.setString(1, tipo);
        ps.setString(2, Estado.ultimo().name());
        if (codigoExcluido != null) {
            ps.setString(3, codigoExcluido);
        }
        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getInt("cantidad");
    }

    private int contarPorProveedor(String rut, String codigoExcluido) throws SQLException {
        String sql = "SELECT COUNT(*) AS cantidad FROM prenda WHERE rut_proveedor=?";
        if (codigoExcluido != null) {
            sql += " AND codigo<>?";
        }
        PreparedStatement ps = coneLocal.prepareStatement(sql);
        ps.setString(1, rut);
        if (codigoExcluido != null) {
            ps.setString(2, codigoExcluido);
        }
        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getInt("cantidad");
    }

    private void cerrarConexion() {
        try {
            if (coneLocal != null && !coneLocal.isClosed()) {
                coneLocal.close();
            }
        } catch (SQLException ex) {
            System.err.println(ex.getMessage());
        }
    }
}
