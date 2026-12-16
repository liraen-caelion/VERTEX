package cl.duoc.vertex.repository;

import cl.duoc.vertex.model.Chaqueta;
import cl.duoc.vertex.model.Pantalon;
import cl.duoc.vertex.model.Polera;
import cl.duoc.vertex.model.Poleron;
import cl.duoc.vertex.model.Prenda;
import cl.duoc.vertex.model.Proveedor;
import cl.duoc.vertex.model.ShortPrenda;
import cl.duoc.vertex.utils.Conexion;

import java.sql.*;
import java.util.ArrayList;

public class PrendaRepository {
    private static final int MAX_PRENDAS_POR_PROVEEDOR = 10;
    private static final int CAPACIDAD_POR_TIPO = 20;

    public boolean agregarPrenda(Prenda p) throws SQLException {
        validar(p);
        String sql = """
                     INSERT INTO prenda(nombre_prenda,marca,color,talla,precio_base,fecha_ingreso,estado,tipo,atributo_uno,atributo_dos,rut_proveedor)
                     VALUES(?,?,?,?,?,?,?,?,?,?,?)
                     """;
        try (Connection cone = new Conexion().getCone();
             PreparedStatement ps = cone.prepareStatement(sql)) {
            cargarParametros(ps, p);
            return ps.executeUpdate() == 1;
        }
    }

    public boolean modificarPrenda(Prenda p) throws SQLException {
        validar(p);
        String sql = """
                     UPDATE prenda
                     SET nombre_prenda=?, marca=?, color=?, talla=?, precio_base=?, fecha_ingreso=?, estado=?, tipo=?, atributo_uno=?, atributo_dos=?, rut_proveedor=?
                     WHERE id_prenda=?
                     """;
        try (Connection cone = new Conexion().getCone();
             PreparedStatement ps = cone.prepareStatement(sql)) {
            cargarParametros(ps, p);
            ps.setInt(12, obtenerId(p.getCodigoIdentificador()));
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
        String sql = """
                     SELECT * FROM prenda
                     INNER JOIN proveedor ON prenda.rut_proveedor = proveedor.rut
                     ORDER BY id_prenda
                     """;
        try (Connection cone = new Conexion().getCone();
             PreparedStatement ps = cone.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                prendas.add(crearPrenda(rs));
            }
        }
        return prendas;
    }

    public Prenda obtenerPrenda(String codigo) throws SQLException {
        return obtenerPrendas().stream()
                .filter(p -> p.getCodigoIdentificador().equalsIgnoreCase(codigo))
                .findFirst()
                .orElse(null);
    }

    public ArrayList<Proveedor> obtenerProveedores() throws SQLException {
        ArrayList<Proveedor> proveedores = new ArrayList<>();
        String sql = "SELECT * FROM proveedor";
        try (Connection cone = new Conexion().getCone();
             PreparedStatement ps = cone.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                proveedores.add(crearProveedor(rs));
            }
        }
        return proveedores;
    }

    public void agregarProveedor(Proveedor p) throws SQLException {
        if (p.getRut().isBlank() || p.getNombreProveedor().isBlank()
                || p.getTelefono().isBlank() || p.getEmpresa().isBlank()) {
            throw new IllegalArgumentException("Complete todos los datos del proveedor");
        }
        if (obtenerProveedores().stream().anyMatch(x -> x.getRut().equalsIgnoreCase(p.getRut()))) {
            throw new IllegalArgumentException("Ya existe un proveedor con ese RUT");
        }
        String sql = "INSERT INTO proveedor VALUES(?,?,?,?)";
        try (Connection cone = new Conexion().getCone();
             PreparedStatement ps = cone.prepareStatement(sql)) {
            ps.setString(1, p.getRut());
            ps.setString(2, p.getNombreProveedor());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getEmpresa());
            ps.executeUpdate();
        }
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
        if (p instanceof Polera pl) {
            ps.setString(9, pl.getTipoManga());
            ps.setString(10, pl.getMaterial());
        } else if (p instanceof Pantalon pa) {
            ps.setString(9, pa.getTipoCorte());
            ps.setString(10, pa.getTipoCintura());
        } else if (p instanceof ShortPrenda sh) {
            ps.setString(9, sh.getTipoCorte());
            ps.setString(10, sh.getLargo());
        } else if (p instanceof Poleron po) {
            ps.setString(9, po.getTipoDiseno());
            ps.setString(10, po.getTipoBolsillo());
        } else if (p instanceof Chaqueta ch) {
            ps.setString(9, ch.getTipoCierre());
            ps.setString(10, ch.getCaracteristica());
        }
        ps.setString(11, p.getProveedor().getRut());
    }

    private Prenda crearPrenda(ResultSet rs) throws SQLException {
        String codigo = String.format("ROP-%04d", rs.getInt("id_prenda"));
        String nombre = rs.getString("nombre_prenda");
        String marca = rs.getString("marca");
        String color = rs.getString("color");
        String talla = rs.getString("talla");
        double precio = rs.getDouble("precio_base");
        java.util.Date fecha = new java.util.Date(rs.getDate("fecha_ingreso").getTime());
        String estado = rs.getString("estado");
        String uno = rs.getString("atributo_uno");
        String dos = rs.getString("atributo_dos");

        Prenda prenda = switch (rs.getString("tipo")) {
            case "POLERA" -> new Polera(codigo, nombre, marca, color, talla, precio, fecha, estado, uno, dos);
            case "PANTALON" -> new Pantalon(codigo, nombre, marca, color, talla, precio, fecha, estado, uno, dos);
            case "SHORT" -> new ShortPrenda(codigo, nombre, marca, color, talla, precio, fecha, estado, uno, dos);
            case "POLERON" -> new Poleron(codigo, nombre, marca, color, talla, precio, fecha, estado, uno, dos);
            default -> new Chaqueta(codigo, nombre, marca, color, talla, precio, fecha, estado, uno, dos);
        };
        prenda.setProveedor(crearProveedor(rs));
        return prenda;
    }

    private Proveedor crearProveedor(ResultSet rs) throws SQLException {
        return new Proveedor(rs.getString("rut"), rs.getString("nombre_proveedor"),
                rs.getString("telefono"), rs.getString("empresa"));
    }

    private int obtenerId(String codigo) {
        if (codigo == null || !codigo.matches("ROP-[0-9]{4}")) {
            throw new IllegalArgumentException("Código de prenda no válido");
        }
        return Integer.parseInt(codigo.substring(4));
    }

    private void validar(Prenda prenda) throws SQLException {
        if (prenda.getProveedor() == null) {
            throw new IllegalArgumentException("Debe seleccionar un proveedor");
        }
        var otras = obtenerPrendas().stream()
                .filter(p -> !p.getCodigoIdentificador().equals(prenda.getCodigoIdentificador()))
                .toList();
        long activasDelTipo = otras.stream()
                .filter(p -> !"Vendido".equals(p.getEstado()) && p.getTipo().equals(prenda.getTipo()))
                .count();
        if (!"Vendido".equals(prenda.getEstado()) && activasDelTipo >= CAPACIDAD_POR_TIPO) {
            throw new IllegalArgumentException("Capacidad máxima de 20 prendas activas por tipo");
        }
        long delProveedor = otras.stream()
                .filter(p -> p.getProveedor().getRut().equals(prenda.getProveedor().getRut()))
                .count();
        if (delProveedor >= MAX_PRENDAS_POR_PROVEEDOR) {
            throw new IllegalArgumentException("El proveedor ya tiene 10 prendas registradas");
        }
    }
}
