package com.dulcegestor.repositorio;

import com.dulcegestor.modelo.Producto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Acceso a datos de la tabla producto en MySQL (mydb).
 */
@Repository
public class ProductoRepository {

    private final JdbcTemplate jdbcTemplate;

    public ProductoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /** Consulta todos los productos ordenados por ID. */
    public List<Producto> listarTodos() {
        String sql = "SELECT id_producto, nombre, precio, stock, id_categoria FROM producto ORDER BY id_producto";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Producto p = new Producto();
            p.setIdProducto(rs.getInt("id_producto"));
            p.setNombre(rs.getString("nombre"));
            p.setPrecio(rs.getDouble("precio"));
            p.setStock(rs.getInt("stock"));
            p.setIdCategoria(rs.getInt("id_categoria"));
            return p;
        });
    }

    /** Inserta un nuevo producto. */
    public void guardar(Producto p) {
        String sql = "INSERT INTO producto (nombre, precio, stock, id_categoria) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, p.getNombre(), p.getPrecio(), p.getStock(), p.getIdCategoria());
    }

    /** Elimina un producto por su ID. */
    public void eliminar(int id) {
        jdbcTemplate.update("DELETE FROM producto WHERE id_producto = ?", id);
    }
}