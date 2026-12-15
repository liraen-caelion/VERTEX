package cl.duoc.vertex.repository;

import cl.duoc.vertex.exception.ReglaNegocioException;
import cl.duoc.vertex.model.Proveedor;

import java.util.ArrayList;
import java.util.List;

public class ProveedorRepository {
    private static final List<Proveedor> PROVEEDORES = new ArrayList<>();

    static {
        reiniciar();
    }

    public static void reiniciar() {
        PROVEEDORES.clear();
        PROVEEDORES.add(new Proveedor("12345678-5", "Andrea Soto", "912345678", "Textiles Andes SpA"));
        PROVEEDORES.add(new Proveedor("15432167-K", "Marcos Rivas", "987654321", "Urban Wear Ltda"));
        PROVEEDORES.add(new Proveedor("17890123-4", "Camila Pérez", "223456789", "Importadora Cordillera"));
    }

    public List<Proveedor> obtenerProveedores() {
        return List.copyOf(PROVEEDORES);
    }

    public boolean agregarProveedor(Proveedor proveedor) {
        for (Proveedor existente : PROVEEDORES) {
            if (existente.getRut().equals(proveedor.getRut())) {
                throw new ReglaNegocioException("Ya existe un proveedor con el RUT " + proveedor.getRut());
            }
        }
        return PROVEEDORES.add(proveedor);
    }
}
