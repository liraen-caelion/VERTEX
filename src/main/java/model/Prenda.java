package model;
import java.util.Date;

public abstract class Prenda implements Icalculable {
    protected String codigoIdentificador;
    protected String nombrePrenda;
    protected String marca;
    protected String color;
    protected String talla;
    protected Double precioBase;
    protected Date fechaIngreso;
    protected Boolean Estado;

    public Prenda() {
    }

    public Prenda(String codigoIdentificador, String nombrePrenda, String marca, String color, String talla, Double precioBase, Date fechaIngreso, Boolean estado) {
        this.codigoIdentificador = codigoIdentificador;
        this.nombrePrenda = nombrePrenda;
        this.marca = marca;
        this.color = color;
        this.talla = talla;
        this.precioBase = precioBase;
        this.fechaIngreso = fechaIngreso;
        Estado = estado;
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

    public Boolean getEstado() {
        return Estado;
    }

    public void setEstado(Boolean estado) {
        Estado = estado;
    }

    @Override
    public String toString() {
        return "Prenda{" +
                "codigoIdentificador='" + codigoIdentificador + '\'' +
                ", nombrePrenda='" + nombrePrenda + '\'' +
                ", marca='" + marca + '\'' +
                ", color='" + color + '\'' +
                ", talla='" + talla + '\'' +
                ", precioBase=" + precioBase +
                ", fechaIngreso=" + fechaIngreso +
                ", Estado=" + Estado +
                '}';
    }

    public abstract String getTipo ();
}
