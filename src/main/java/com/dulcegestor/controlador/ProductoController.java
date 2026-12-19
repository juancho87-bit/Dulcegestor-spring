package com.dulcegestor.controlador;

import com.dulcegestor.modelo.Producto;
import com.dulcegestor.servicio.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Controlador web básico para listar, registrar y eliminar productos.
 */
@Controller
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    /** Muestra el listado de productos desde MySQL. */
    @GetMapping("/productos")
    public String listar(Model model) {
        model.addAttribute("productos", service.listarProductos());
        return "productos";
    }

    /** Abre el formulario para registrar un nuevo producto. */
    @GetMapping("/productos/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("producto", new Producto());
        return "formulario";
    }

    /** Guarda un producto enviado por POST desde el formulario. */
    @PostMapping("/productos/guardar")
    public String guardar(@ModelAttribute Producto producto) {
        service.registrarProducto(producto);
        return "redirect:/productos";
    }

    /** Elimina un producto por su ID. */
    @GetMapping("/productos/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        service.eliminarProducto(id);
        return "redirect:/productos";
    }
}