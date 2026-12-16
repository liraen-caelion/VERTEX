package cl.duoc.vertex.model;

import java.util.Date;

public class Pantalon extends Prenda {
    private String tipoCorte;
    private String tipoCintura;

    public Pantalon() {
    }

    public Pantalon(String codigoIdentificador, String nombrePrenda, String marca, String color, String talla, Double precioBase, Date fechaIngreso, String estado, String tipoCorte, String tipoCintura) {
        super(codigoIdentificador, nombrePrenda, marca, color, talla, precioBase, fechaIngreso, estado);
        this.tipoCorte = tipoCorte;
        this.tipoCintura = tipoCintura;
    }

    public String getTipoCorte() {
        return tipoCorte;
    }

    public void setTipoCorte(String tipoCorte) {
        this.tipoCorte = tipoCorte;
    }

    public String getTipoCintura() {
        return tipoCintura;
    }

    public void setTipoCintura(String tipoCintura) {
        this.tipoCintura = tipoCintura;
    }

    @Override
    public String toString() {
        return "Pantalon{" +
                "tipoCorte='" + tipoCorte + '\'' +
                ", tipoCintura='" + tipoCintura + '\'' +
                '}';
    }

    @Override
    public String getTipo() {
        return "PANTALON";
    }

    @Override
    public double calculaPrecioVenta() {
        return precioBase * 1.40;
    }
}
