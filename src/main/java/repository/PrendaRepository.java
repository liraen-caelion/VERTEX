    package cl.duoc.vertex.repository;

import cl.duoc.vertex.exception.ReglaNegocioException;
import cl.duoc.vertex.model.Prenda;
import cl.duoc.vertex.model.enums.Estado;

import java.util.ArrayList;
import java.util.List;

public class PrendaRepository {
    public static final int MAX_PRENDAS_POR_PROVEEDOR = 10;
    public static final int CAPACIDAD_POR_TIPO = 20;
    private static final int MAX_CODIGO = 9999;

    private static final List<Prenda> PRENDAS = new ArrayList<>();
    private static int ultimoNumero = 0;

    public static void reiniciar() {
        PRENDAS.clear();
        ultimoNumero = 0;
    }

    public List<Prenda> obtenerPrendas() {
        return List.copyOf(PRENDAS);
    }

    public Prenda obtenerPrenda(String codigo) {
        int indice = indiceDe(codigo);
        return indice < 0 ? null : PRENDAS.get(indice);
    }

    public boolean agregarPrenda(Prenda prenda) {
        if (ultimoNumero >= MAX_CODIGO) {
            throw new ReglaNegocioException("Se agotaron los códigos disponibles (ROP-9999)");
        }
        validarReglas(prenda, null);
        ultimoNumero++;
        prenda.asignarCodigo(String.format("ROP-%04d", ultimoNumero));
        return PRENDAS.add(prenda);
    }

    public boolean modificarPrenda(Prenda prenda) {
        int indice = indiceDe(prenda.getCodigo());
        if (indice < 0) {
            return false;
        }
        validarReglas(prenda, prenda.getCodigo());
        PRENDAS.set(indice, prenda);
        return true;
    }

    public boolean eliminarPrenda(String codigo) {
        return PRENDAS.removeIf(p -> p.getCodigo().equals(codigo));
    }

    public int contarActivasPorTipo(String tipo) {
        return contarActivasPorTipo(tipo, null);
    }

    public int contarPorProveedor(String rut) {
        return contarPorProveedor(rut, null);
    }

    private int contarActivasPorTipo(String tipo, String codigoExcluido) {
        int cantidad = 0;
        for (Prenda p : PRENDAS) {
            if (p.getTipo().equals(tipo) && p.getEstado() != Estado.ultimo()
                    && !p.getCodigo().equals(codigoExcluido)) {
                cantidad++;
            }
        }
        return cantidad;
    }

    private int contarPorProveedor(String rut, String codigoExcluido) {
        int cantidad = 0;
        for (Prenda p : PRENDAS) {
            if (p.getProveedor().getRut().equals(rut) && !p.getCodigo().equals(codigoExcluido)) {
                cantidad++;
            }
        }
        return cantidad;
    }

    private int indiceDe(String codigo) {
        if (codigo == null) {
            return -1;
        }
        for (int i = 0; i < PRENDAS.size(); i++) {
            if (PRENDAS.get(i).getCodigo().equals(codigo)) {
                return i;
            }
        }
        return -1;
    }

    private void validarReglas(Prenda prenda, String codigoExcluido) {
        if (prenda.getEstado() != Estado.ultimo()
                && contarActivasPorTipo(prenda.getTipo(), codigoExcluido) >= CAPACIDAD_POR_TIPO) {
            throw new ReglaNegocioException("No se puede guardar: ya hay " + CAPACIDAD_POR_TIPO
                    + " prendas de tipo " + prenda.getTipo() + " en estado Disponible o Reservado "
                    + "(capacidad máxima por tipo, sin contar las vendidas)");
        }
        if (contarPorProveedor(prenda.getProveedor().getRut(), codigoExcluido) >= MAX_PRENDAS_POR_PROVEEDOR) {
            throw new ReglaNegocioException("No se puede guardar: el proveedor "
                    + prenda.getProveedor().getEmpresa() + " ya tiene " + MAX_PRENDAS_POR_PROVEEDOR
                    + " prendas registradas (máximo permitido por proveedor)");
        }
    }
}
