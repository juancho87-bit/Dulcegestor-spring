package com.dulcegestor.servicio;

import com.dulcegestor.modelo.Producto;
import com.dulcegestor.repositorio.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Reglas básicas del módulo de productos.
 */
@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    /** Devuelve la lista de todos los productos. */
    public List<Producto> listarProductos() {
        return repository.listarTodos();
    }

    /** Valida datos básicos y guarda el producto. */
    public void registrarProducto(Producto producto) {
        if (producto.getPrecio() < 0) {
            producto.setPrecio(0);
        }
        if (producto.getStock() < 0) {
            producto.setStock(0);
        }
        repository.guardar(producto);
    }

    /** Elimina un producto por su ID. */
    public void eliminarProducto(int id) {
        repository.eliminar(id);
    }
}