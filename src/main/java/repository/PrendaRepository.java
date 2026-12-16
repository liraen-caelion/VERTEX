package cl.duoc.vertex.repository;

import cl.duoc.vertex.model.Chaqueta;
import cl.duoc.vertex.model.Pantalon;
import cl.duoc.vertex.model.Polera;
import cl.duoc.vertex.model.Poleron;
import cl.duoc.vertex.model.Prenda;
import cl.duoc.vertex.model.Proveedor;
import cl.duoc.vertex.model.ShortPrenda;
import cl.duoc.vertex.utils.Conexion;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PrendaRepository {
    private static final int CAPACIDAD_POR_TIPO = 20;

    public boolean agregarPrenda(Prenda prenda) throws SQLException {
        validar(prenda);
        String sql = "INSERT INTO prenda(nombre_prenda,marca,color,talla,precio_base,fecha_ingreso,estado,tipo,atributo_uno,atributo_dos,rut_proveedor) VALUES(?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection cone = new Conexion().getCone();
             PreparedStatement ps = cone.prepareStatement(sql)) {
            cargarParametros(ps, prenda);
            return ps.executeUpdate() == 1;
        }
    }

    public boolean modificarPrenda(Prenda prenda) throws SQLException {
        validar(prenda);
        String sql = "UPDATE prenda SET nombre_prenda=?, marca=?, color=?, talla=?, precio_base=?, fecha_ingreso=?, estado=?, tipo=?, atributo_uno=?, atributo_dos=?, rut_proveedor=? WHERE id_prenda=?";
        try (Connection cone = new Conexion().getCone();
             PreparedStatement ps = cone.prepareStatement(sql)) {
            cargarParametros(ps, prenda);
            ps.setInt(12, obtenerId(prenda.getCodigoIdentificador()));
            return ps.executeUpdate() == 1;
        }
    }

    public boolean eliminarPrenda(String codigo) throws SQLException {
        String sql = "DELETE FROM prenda WHERE id_prenda=?";
        try (Connection cone = new Conexion().getCone();
             PreparedStatement ps = cone.prepareStatement(sql)) {
            ps.setInt(1, obtenerId(codigo));
            return ps.executeUpdate() == 1;
        }
    }

    public ArrayList<Prenda> obtenerPrendas() throws SQLException {
        ArrayList<Prenda> prendas = new ArrayList<>();
        String sql = "SELECT * FROM prenda INNER JOIN proveedor ON prenda.rut_proveedor=proveedor.rut ORDER BY id_prenda";
        try (Connection cone = new Conexion().getCone();
             PreparedStatement ps = cone.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) prendas.add(crearPrenda(rs));
        }
        return prendas;
    }

    public Prenda obtenerPrenda(String codigo) throws SQLException {
        return obtenerPrendas().stream()
                .filter(p -> p.getCodigoIdentificador().equalsIgnoreCase(codigo))
                .findFirst().orElse(null);
    }

    public ArrayList<Proveedor> obtenerProveedores() throws SQLException {
        ArrayList<Proveedor> proveedores = new ArrayList<>();
        try (Connection cone = new Conexion().getCone();
             PreparedStatement ps = cone.prepareStatement("SELECT * FROM proveedor");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) proveedores.add(crearProveedor(rs));
        }
        return proveedores;
    }

    public void agregarProveedor(Proveedor p) throws SQLException {
        if (p == null || p.getRut() == null || p.getNombreProveedor() == null || p.getTelefono() == null || p.getEmpresa() == null
                || p.getRut().isBlank() || p.getNombreProveedor().isBlank() || p.getTelefono().isBlank() || p.getEmpresa().isBlank()) {
            throw new IllegalArgumentException("Complete todos los datos del proveedor");
        }
        if (!p.getRut().trim().matches("[0-9]{7,8}-[0-9Kk]")) throw new IllegalArgumentException("El RUT debe tener formato 12345678-9");
        if (!p.getTelefono().trim().matches("[0-9]{9}")) throw new IllegalArgumentException("El teléfono debe contener exactamente 9 dígitos");
        if (obtenerProveedores().stream().anyMatch(x -> x.getRut().equalsIgnoreCase(p.getRut()))) throw new IllegalArgumentException("Ya existe un proveedor con ese RUT");

        String sql = "INSERT INTO proveedor VALUES(?,?,?,?)";
        try (Connection cone = new Conexion().getCone(); PreparedStatement ps = cone.prepareStatement(sql)) {
            ps.setString(1, p.getRut());
            ps.setString(2, p.getNombreProveedor());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getEmpresa());
            ps.executeUpdate();
        }
    }

    private void validar(Prenda prenda) throws SQLException {
        if (prenda == null) throw new IllegalArgumentException("No se recibió una prenda válida");
        if (prenda.getNombrePrenda() == null || prenda.getNombrePrenda().isBlank()
                || prenda.getMarca() == null || prenda.getMarca().isBlank()
                || prenda.getColor() == null || prenda.getColor().isBlank()) throw new IllegalArgumentException("Nombre, marca y color son obligatorios");
        if (prenda.getPrecioBase() == null || !Double.isFinite(prenda.getPrecioBase()) || prenda.getPrecioBase() <= 0) throw new IllegalArgumentException("El precio base debe ser un número mayor a cero");
        if (prenda.getFechaIngreso() == null) throw new IllegalArgumentException("Debe indicar la fecha de ingreso");
        if (prenda.getFechaIngreso().after(new java.util.Date())) throw new IllegalArgumentException("La fecha de ingreso no puede ser futura");
        if (prenda.getProveedor() == null) throw new IllegalArgumentException("Debe seleccionar un proveedor");
        if (!List.of("XS", "S", "M", "L", "XL", "XXL").contains(prenda.getTalla())) throw new IllegalArgumentException("La talla seleccionada no es válida");
        if (!List.of("Disponible", "Reservado", "Vendido").contains(prenda.getEstado())) throw new IllegalArgumentException("El estado seleccionado no es válido");
        if (!List.of("POLERA", "PANTALON", "SHORT", "POLERON", "CHAQUETA").contains(prenda.getTipo())) throw new IllegalArgumentException("El tipo de prenda no es válido");
        List<Prenda> otras = obtenerPrendas().stream().filter(p -> !p.getCodigoIdentificador().equals(prenda.getCodigoIdentificador())).toList();
        long activasDelTipo = otras.stream().filter(p -> !"Vendido".equals(p.getEstado()) && p.getTipo().equals(prenda.getTipo())).count();
        if (!"Vendido".equals(prenda.getEstado()) && activasDelTipo >= CAPACIDAD_POR_TIPO) throw new IllegalArgumentException("Capacidad máxima de 20 prendas activas para el tipo " + prenda.getTipo());
    }

    private void cargarParametros(PreparedStatement ps, Prenda p) throws SQLException {
        ps.setString(1, p.getNombrePrenda());
        ps.setString(2, p.getMarca());
        ps.setString(3, p.getColor());
        ps.setString(4, p.getTalla());
        ps.setDouble(5, p.getPrecioBase());
        ps.setDate(6, new Date(p.getFechaIngreso().getTime()));
        ps.setString(7, p.getEstado());
        ps.setString(8, p.getTipo());
        if (p instanceof Polera pl) { ps.setString(9, pl.getTipoManga()); ps.setString(10, pl.getMaterial()); }
        else if (p instanceof Pantalon pa) { ps.setString(9, pa.getTipoCorte()); ps.setString(10, pa.getTipoCintura()); }
        else if (p instanceof ShortPrenda sh) { ps.setString(9, sh.getTipoCorte()); ps.setString(10, sh.getLargo()); }
        else if (p instanceof Poleron po) { ps.setString(9, po.getTipoDiseno()); ps.setString(10, po.getTipoBolsillo()); }
        else if (p instanceof Chaqueta ch) { ps.setString(9, ch.getTipoCierre()); ps.setString(10, ch.getCaracteristica()); }
        ps.setString(11, p.getProveedor().getRut());
    }

    private Prenda crearPrenda(ResultSet rs) throws SQLException {
        String codigo = String.format("ROP-%04d", rs.getInt("id_prenda"));
        String uno = rs.getString("atributo_uno");
        String dos = rs.getString("atributo_dos");
        Prenda p = switch (rs.getString("tipo")) {
            case "POLERA" -> new Polera(codigo, rs.getString("nombre_prenda"), rs.getString("marca"), rs.getString("color"), rs.getString("talla"), rs.getDouble("precio_base"), new java.util.Date(rs.getDate("fecha_ingreso").getTime()), rs.getString("estado"), uno, dos);
            case "PANTALON" -> new Pantalon(codigo, rs.getString("nombre_prenda"), rs.getString("marca"), rs.getString("color"), rs.getString("talla"), rs.getDouble("precio_base"), new java.util.Date(rs.getDate("fecha_ingreso").getTime()), rs.getString("estado"), uno, dos);
            case "SHORT" -> new ShortPrenda(codigo, rs.getString("nombre_prenda"), rs.getString("marca"), rs.getString("color"), rs.getString("talla"), rs.getDouble("precio_base"), new java.util.Date(rs.getDate("fecha_ingreso").getTime()), rs.getString("estado"), uno, dos);
            case "POLERON" -> new Poleron(codigo, rs.getString("nombre_prenda"), rs.getString("marca"), rs.getString("color"), rs.getString("talla"), rs.getDouble("precio_base"), new java.util.Date(rs.getDate("fecha_ingreso").getTime()), rs.getString("estado"), uno, dos);
            default -> new Chaqueta(codigo, rs.getString("nombre_prenda"), rs.getString("marca"), rs.getString("color"), rs.getString("talla"), rs.getDouble("precio_base"), new java.util.Date(rs.getDate("fecha_ingreso").getTime()), rs.getString("estado"), uno, dos);
        };
        p.setProveedor(crearProveedor(rs));
        return p;
    }

    private Proveedor crearProveedor(ResultSet rs) throws SQLException {
        return new Proveedor(rs.getString("rut"), rs.getString("nombre_proveedor"), rs.getString("telefono"), rs.getString("empresa"));
    }

    private int obtenerId(String codigo) {
        if (codigo == null || !codigo.matches("ROP-[0-9]{4}")) throw new IllegalArgumentException("Código de prenda no válido");
        return Integer.parseInt(codigo.substring(4));
    }
}
