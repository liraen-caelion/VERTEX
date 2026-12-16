package cl.duoc.vertex.model;

import java.util.Date;

public class Poleron extends Prenda {
    private String tipoDiseno;
    private String tipoBolsillo;

    public Poleron() {
    }

    public Poleron(String codigoIdentificador, String nombrePrenda, String marca, String color, String talla, Double precioBase, Date fechaIngreso, String estado, String tipoDiseno, String tipoBolsillo) {
        super(codigoIdentificador, nombrePrenda, marca, color, talla, precioBase, fechaIngreso, estado);
        this.tipoDiseno = tipoDiseno;
        this.tipoBolsillo = tipoBolsillo;
    }

    public String getTipoDiseno() {
        return tipoDiseno;
    }

    public void setTipoDiseno(String tipoDiseno) {
        this.tipoDiseno = tipoDiseno;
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
                "tipoDiseno='" + tipoDiseno + '\'' +
                ", tipoBolsillo='" + tipoBolsillo + '\'' +
                '}';
    }

    @Override
    public String getTipo() {
        return "POLERON";
    }

    @Override
    public double calculaPrecioVenta() {
        return precioBase * 1.45;
    }
}
