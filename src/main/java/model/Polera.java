package cl.duoc.vertex.model;

import java.util.Date;

public class Polera extends Prenda {
    private String tipoManga;
    private String material;

    public Polera() {
    }

    public Polera(String codigoIdentificador, String nombrePrenda, String marca, String color, String talla, Double precioBase, Date fechaIngreso, String estado, String tipoManga, String material) {
        super(codigoIdentificador, nombrePrenda, marca, color, talla, precioBase, fechaIngreso, estado);
        this.tipoManga = tipoManga;
        this.material = material;
    }

    public String getTipoManga() {
        return tipoManga;
    }

    public void setTipoManga(String tipoManga) {
        this.tipoManga = tipoManga;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public String toString() {
        return "Polera{" +
                "tipoManga='" + tipoManga + '\'' +
                ", material='" + material + '\'' +
                '}';
    }

    @Override
    public String getTipo() {
        return "POLERA";
    }

    @Override
    public double calculaPrecioVenta() {
        return precioBase * 1.30;
    }
}
