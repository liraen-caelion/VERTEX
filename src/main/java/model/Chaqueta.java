package cl.duoc.vertex.model;

import java.util.Date;

public class Chaqueta extends Prenda {
    private String tipoCierre;
    private String caracteristica;

    public Chaqueta() {
    }

    public Chaqueta(String codigoIdentificador, String nombrePrenda, String marca, String color, String talla, Double precioBase, Date fechaIngreso, String estado, String tipoCierre, String caracteristica) {
        super(codigoIdentificador, nombrePrenda, marca, color, talla, precioBase, fechaIngreso, estado);
        this.tipoCierre = tipoCierre;
        this.caracteristica = caracteristica;
    }

    public String getTipoCierre() {
        return tipoCierre;
    }

    public void setTipoCierre(String tipoCierre) {
        this.tipoCierre = tipoCierre;
    }

    public String getCaracteristica() {
        return caracteristica;
    }

    public void setCaracteristica(String caracteristica) {
        this.caracteristica = caracteristica;
    }

    @Override
    public String toString() {
        return "Chaqueta{" +
                "tipoCierre='" + tipoCierre + '\'' +
                ", caracteristica='" + caracteristica + '\'' +
                '}';
    }

    @Override
    public String getTipo() {
        return "CHAQUETA";
    }

    @Override
    public double calculaPrecioVenta() {
        return precioBase * 1.50;
    }
}

