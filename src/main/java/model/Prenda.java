package cl.duoc.vertex.model;

import java.util.Date;

public abstract class Prenda implements IServicio {
    protected String codigoIdentificador;
    protected String nombrePrenda;
    protected String marca;
    protected String color;
    protected String talla;
    protected Double precioBase;
    protected Date fechaIngreso;
    protected String estado;
    protected Proveedor proveedor;

    public Prenda() {
    }

    public Prenda(String codigoIdentificador, String nombrePrenda, String marca, String color, String talla, Double precioBase, Date fechaIngreso, String estado) {
        this.codigoIdentificador = codigoIdentificador;
        this.nombrePrenda = nombrePrenda;
        this.marca = marca;
        this.color = color;
        this.talla = talla;
        this.precioBase = precioBase;
        this.fechaIngreso = fechaIngreso;
        this.estado = estado;
    }

    public String getCodigoIdentificador() {
        return codigoIdentificador;
    }

    public void setCodigoIdentificador(String codigoIdentificador) {
        this.codigoIdentificador = codigoIdentificador;
    }

    public String getNombrePrenda() {
        return nombrePrenda;
    }

    public void setNombrePrenda(String nombrePrenda) {
        this.nombrePrenda = nombrePrenda;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public Double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(Double precioBase) {
        this.precioBase = precioBase;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public String getEmpresaProveedor() {
        return proveedor == null ? "" : proveedor.getEmpresa();
    }

    public double getPrecioVenta() {
        return calculaPrecioVenta();
    }

    public double getRecargo() {
        return calcularRecargo();
    }

    @Override
    public double calcularRecargo() {
        return calculaPrecioVenta() - precioBase;
    }

    @Override
    public String toString() {
        return "Prenda{" +
                "codigoIdentificador='" + codigoIdentificador + '\'' +
                ", nombrePrenda='" + nombrePrenda + '\'' +
                ", marca='" + marca + '\'' +
                ", color='" + color + '\'' +
                ", talla='" + talla + '\'' +
                ", precioBase='" + precioBase + '\'' +
                ", fechaIngreso='" + fechaIngreso + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }

    public abstract String getTipo();
}
