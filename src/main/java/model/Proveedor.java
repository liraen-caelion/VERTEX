package model;

public class Proveedor {
    private String rut;
    private String nombreProveedor;
    private String telefono;
    private String empresa;

    public Proveedor() {
    }

    public Proveedor(String rut, String nombreProveedor, String telefono, String empresa) {
        this.rut = rut;
        this.nombreProveedor = nombreProveedor;
        this.telefono = telefono;
        this.empresa = empresa;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombreProveedor() {
        return nombreProveedor;
    }

    public void setNombreProveedor(String nombreProveedor) {
        this.nombreProveedor = nombreProveedor;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    @Override
    public String toString() {
        return "Proveedor{" +
                "rut='" + rut + '\'' +
                ", nombreProveedor='" + nombreProveedor + '\'' +
                ", telefono='" + telefono + '\'' +
                ", empresa='" + empresa + '\'' +
                '}';
    }
}
