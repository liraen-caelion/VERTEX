package cl.duoc.vertex.model;

import java.util.Date;

public class ShortPrenda extends Prenda {
    private String tipoCorte;
    private String largo;

    public ShortPrenda() {
    }

    public ShortPrenda(String codigoIdentificador, String nombrePrenda, String marca, String color, String talla, Double precioBase, Date fechaIngreso, String estado, String tipoCorte, String largo) {
        super(codigoIdentificador, nombrePrenda, marca, color, talla, precioBase, fechaIngreso, estado);
        this.tipoCorte = tipoCorte;
        this.largo = largo;
    }

    public String getTipoCorte() {
        return tipoCorte;
    }

    public void setTipoCorte(String tipoCorte) {
        this.tipoCorte = tipoCorte;
    }

    public String getLargo() {
        return largo;
    }

    public void setLargo(String largo) {
        this.largo = largo;
    }

    @Override
    public String toString() {
        return "ShortPrenda{" +
                "tipoCorte='" + tipoCorte + '\'' +
                ", largo='" + largo + '\'' +
                '}';
    }

    @Override
    public String getTipo() {
        return "SHORT";
    }

    @Override
    public double calculaPrecioVenta() {
        return precioBase * 1.35;
    }
}

