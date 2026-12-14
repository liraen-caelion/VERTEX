package model;

import java.util.Date;

public class Short extends Prenda {
    private String tipoShort;
    private String tipoLargo;

    public Short() {
    }

    public Short(String codigoIdentificador, String nombrePrenda, String marca, String color, String talla, Double precioBase, Date fechaIngreso, Boolean estado, String tipoShort, String tipoLargo) {
        super(codigoIdentificador, nombrePrenda, marca, color, talla, precioBase, fechaIngreso, estado);
        this.tipoShort = tipoShort;
        this.tipoLargo = tipoLargo;
    }

    public String getTipoShort() {
        return tipoShort;
    }

    public void setTipoShort(String tipoShort) {
        this.tipoShort = tipoShort;
    }

    public String getTipoLargo() {
        return tipoLargo;
    }

    public void setTipoLargo(String tipoLargo) {
        this.tipoLargo = tipoLargo;
    }

    @Override
    public String toString() {
        return "Short{" +
                "tipoShort='" + tipoShort + '\'' +
                ", tipoLargo='" + tipoLargo + '\'' +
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
