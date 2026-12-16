package cl.duoc.vertex.repository;

import cl.duoc.vertex.model.Prenda;
import cl.duoc.vertex.model.enums.Estado;
import cl.duoc.vertex.model.enums.TipoPrenda;
import cl.duoc.vertex.utils.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PrendaRepository {

    public static final int MAX_PRENDAS_POR_PROVEEDOR = 10;
    public static final int CAPACIDAD_POR_TIPO = 20;

    private Connection coneLocal;

    public PrendaRepository() {
    }

    // ======================= CRUD =======================

    public boolean agregarPrenda(Prenda prenda) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();

            validarReglas(prenda, null);

            String codigo = generarCodigo();
            prenda.asignarCodigo(codigo);

            String sql = """
                         INSERT INTO prenda(codigoIdentificador, nombrePrenda, marca, color, talla, precioBase,
                                            fechaIngreso, estado, tipo, rut,
                                            tipoManga, material, tipoCorte, tipoCintura, tipoLargo,
                                            diseno, tipoBolsillo, impermeable)
                         VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)
                         """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, prenda.getCodigo());
            ps.setString(2, prenda.getNombre());
            ps.setString(3, prenda.getMarca());
            ps.setString(4, prenda.getColor());
            ps.setString(5, prenda.getTalla().name());
            ps.setBigDecimal(6, prenda.getPrecioBase());
            ps.setDate(7, Date.valueOf(prenda.getFechaIngreso()));
            ps.setString(8, prenda.getEstado().name());
            ps.setString(9, prenda.getTipo().name());
            ps.setString(10, prenda.getProveedor().getRut());

            setCamposEspecificos(ps, prenda, 11, 12, 13, 14, 15, 16, 17, 18, 19);

            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
            throw ex; 
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return resp;
    }

    public boolean modificarPrenda(Prenda prenda) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();

            validarReglas(prenda, prenda.getCodigo());

            String sql = """
                         UPDATE prenda
                         SET nombre=?, marca=?, color=?, talla=?, precioBase=?,
                             fechaIngreso=?, estado=?, tipo=?, rut=?,
                             tipoManga=?, material=?, tipoCorte=?, tipoCintura=?, tipoLargo=?,
                             diseno=?, tipoBolsillo=?, impermeable=?
                         WHERE codigoIdentificador=?
                         """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, prenda.getNombre());
            ps.setString(2, prenda.getMarca());
            ps.setString(3, prenda.getColor());
            ps.setString(4, prenda.getTalla().name());
            ps.setBigDecimal(5, prenda.getPrecioBase());
            ps.setDate(6, Date.valueOf(prenda.getFechaIngreso()));
            ps.setString(7, prenda.getEstado().name());
            ps.setString(8, prenda.getTipo().name());
            ps.setString(9, prenda.getProveedor().getRut());

            setCamposEspecificos(ps, prenda, 10, 11, 12, 13, 14, 15, 16, 17, 18);

            ps.setString(19, prenda.getCodigo());

            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
            throw ex;
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return resp;
    }

    public boolean eliminarPrenda(String codigo) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                         DELETE FROM prenda
                         WHERE codigoIdentificador=?
                         """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
            throw ex;
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return resp;
    }

    public List<Prenda> obtenerPrendas() throws SQLException {
        List<Prenda> prendas = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM prenda";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                prendas.add(mapearPrenda(rs));
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
            throw ex;
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return prendas;
    }

    public Prenda obtenerPrenda(String codigo) throws SQLException {
        Prenda prenda = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM prenda WHERE codigoIdentificador=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                prenda = mapearPrenda(rs);
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
            throw ex;
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return prenda;
    }

    private void setCamposEspecificos(PreparedStatement ps, Prenda p,
                                      int mangaIdx, int materialIdx, int corteIdx,
                                      int cinturaIdx, int largoIdx, int disenoIdx,
                                      int bolsilloIdx, int cierreIdx, int impermeableIdx)
            throws SQLException {
        ps.setNull(mangaIdx, Types.VARCHAR);
        ps.setNull(materialIdx, Types.VARCHAR);
        ps.setNull(corteIdx, Types.VARCHAR);
        ps.setNull(cinturaIdx, Types.VARCHAR);
        ps.setNull(largoIdx, Types.VARCHAR);
        ps.setNull(disenoIdx, Types.VARCHAR);
        ps.setNull(bolsilloIdx, Types.VARCHAR);
        ps.setNull(cierreIdx, Types.VARCHAR);
        ps.setNull(impermeableIdx, Types.BOOLEAN);

        switch (p.getTipo()) {
            case Polera -> {
                ps.setString(mangaIdx, p.getManga());
                ps.setString(materialIdx, p.getMaterial());
            }
            case Pantalón -> {
                ps.setString(corteIdx, p.getCorte());
                ps.setString(cinturaIdx, p.getCintura());
            }
            case Short -> {
                ps.setString(corteIdx, p.getCorte());
                ps.setString(largoIdx, p.getLargo());
            }
            case Polerón -> {
                ps.setString(disenoIdx, p.getDiseno());
                ps.setString(bolsilloIdx, p.getBolsillo());
            }
            case Chaqueta -> {
                ps.setString(cierreIdx, p.getCierre());
                ps.setBoolean(impermeableIdx, p.isImpermeable());
            }
        }
    }

    private Prenda mapearPrenda(ResultSet rs) throws SQLException {
        Prenda p = new Prenda();
        p.asignarCodigo(rs.getString("codigo"));
        p.setNombre(rs.getString("nombre"));
        p.setMarca(rs.getString("marca"));
        p.setColor(rs.getString("color"));
        p.setTalla(rs.getString("talla"));
        p.setPrecioBase(rs.getBigDecimal("precioBase"));
        p.setFechaIngreso(rs.getDate("fechaIngreso").toLocalDate());
        p.setEstado(Estado.valueOf(rs.getString("estado")));
        p.setTipo(TipoPrenda.valueOf(rs.getString("tipo")));

        p.getProveedor().setRut(rs.getString("rut"));

        switch (p.getTipo()) {
            case Polera -> {
                p.setManga(rs.getString("tipoManga"));
                p.setMaterial(rs.getString("material"));
            }
            case Pantalón -> {
                p.setCorte(rs.getString("tipoCorte"));
                p.setCintura(rs.getString("tipoCintura"));
            }
            case Short -> {
                p.setCorte(rs.getString("corte"));
                p.setLargo(rs.getString("largo"));
            }
            case Polerón -> {
                p.setDiseno(rs.getString("diseno"));
                p.setBolsillo(rs.getString("tipoBolsillo"));
            }
            case Chaqueta -> {
                p.setCierre(rs.getString("cierre"));
                p.setImpermeable(rs.getBoolean("impermeable"));
            }
        }
        return p;
    }


    private String generarCodigo() throws SQLException {
        String sql = "SELECT COALESCE(MAX(CAST(SUBSTRING(codigo,5) AS UNSIGNED)),0) FROM prenda";
        int ultimo;
        try (PreparedStatement ps = coneLocal.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            ultimo = rs.getInt(1);
        }
        if (ultimo >= 9999) {
            throw new ReglaNegocioException("Se agotaron los códigos disponibles (ROP-9999)");
        }
        return String.format("ROP-%04d", ultimo + 1);
    }


    private void validarReglas(Prenda prenda, String codigoExcluido) throws SQLException {
        if (prenda.getEstado() != Estado.VENDIDO
                && contarActivasPorTipo(prenda.getTipo(), codigoExcluido) >= CAPACIDAD_POR_TIPO) {
            throw new ReglaNegocioException("No se puede guardar: ya hay " + CAPACIDAD_POR_TIPO
                    + " prendas de tipo " + prenda.getTipo() + " en estado Disponible o Reservado "
                    + "(capacidad máxima por tipo, sin contar las vendidas)");
        }
        if (contarPorProveedor(prenda.getProveedor().getRut(), codigoExcluido) >= MAX_PRENDAS_POR_PROVEEDOR) {
            throw new ReglaNegocioException("No se puede guardar: el proveedor "
                    + prenda.getProveedor().getEmpresa() + " ya tiene " + MAX_PRENDAS_POR_PROVEEDOR
                    + " prendas registradas (máximo permitido por proveedor)");
        }
    }

    public int contarActivasPorTipo(TipoPrenda tipo) throws SQLException {
        return contarActivasPorTipo(tipo, null);
    }

    public int contarPorProveedor(String rut) throws SQLException {
        return contarPorProveedor(rut, null);
    }

    private int contarActivasPorTipo(TipoPrenda tipo, String codigoExcluido) throws SQLException {
        String sql = """
                     SELECT COUNT(*) FROM prenda
                     WHERE tipo = ? AND estado <> ? AND codigo <> COALESCE(?, '')
                     """;
        try (PreparedStatement ps = coneLocal.prepareStatement(sql)) {
            ps.setString(1, tipo.name());
            ps.setString(2, Estado.VENDIDO.name());
            ps.setString(3, codigoExcluido);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    private int contarPorProveedor(String rut, String codigoExcluido) throws SQLException {
        String sql = """
                     SELECT COUNT(*) FROM prenda
                     WHERE rut_proveedor = ? AND codigo <> COALESCE(?, '')
                     """;
        try (PreparedStatement ps = coneLocal.prepareStatement(sql)) {
            ps.setString(1, rut);
            ps.setString(2, codigoExcluido);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }
}
