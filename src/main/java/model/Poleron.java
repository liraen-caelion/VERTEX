package model;

import java.util.Date;

public class Poleron extends Prenda {
    private String disenio;
    private String tipoBolsillo;

    public Poleron() {
    }

    public Poleron(String codigoIdentificador, String nombrePrenda, String marca, String color, String talla, Double precioBase, Date fechaIngreso, Boolean estado, String disenio, String tipoBolsillo) {
        super(codigoIdentificador, nombrePrenda, marca, color, talla, precioBase, fechaIngreso, estado);
        this.disenio = disenio;
        this.tipoBolsillo = tipoBolsillo;
    }

    public String getDisenio() {
        return disenio;
    }

    public void setDisenio(String disenio) {
        this.disenio = disenio;
    }

    public String getTipoBolsillo() {
        return tipoBolsillo;
    }

    public void setTipoBolsillo(String tipoBolsillo) {
        this.tipoBolsillo = tipoBolsillo;
    }

    @Override
    public String toString() {
        return "Poleron{" +
                "disenio='" + disenio + '\'' +
                ", tipoBolsillo='" + tipoBolsillo + '\'' +
                '}';
    }

    @Override
    public String getTipo() {
        return "Poleron";
    }


    @Override
    public double calculaPrecioVenta() {
        return precioBase * 1.45;
    }
}
