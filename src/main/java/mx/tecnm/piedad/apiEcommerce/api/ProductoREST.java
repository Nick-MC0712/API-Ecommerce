package mx.tecnm.piedad.apiEcommerce.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.tecnm.piedad.apiEcommerce.DAO.ProductoJDBC;
import mx.tecnm.piedad.apiEcommerce.DTO.Producto;

@RestController
@RequestMapping("/api/productos")
public class ProductoREST {
    @Autowired
    //Inyección de dependencias
    ProductoJDBC repositorio;

    //endpoint para recuperar todos los productos
    @GetMapping
    public List<Producto> getProductos() {
        return repositorio.getProductos();
    }

    //endpoint para recuperar productos por su id
    @GetMapping("/{id}")
    public ResponseEntity<Producto> getProductoById(@PathVariable String id) {
        try {
            return ResponseEntity.ok(repositorio.getProductoById(id));
        } catch (DataAccessException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    //endpoint para crear un nuevo producto
    @PostMapping
    public Producto createProducto(@RequestBody Producto producto) {
        Producto productoCreado = repositorio.createProducto(producto);
        return productoCreado;
    }

    //endpoint para actualizar un producto
    @PutMapping("/{id}")
    public ResponseEntity<Producto> updateProducto(@PathVariable String id, @RequestBody Producto producto) {
        try {
            repositorio.getProductoById(id);
            Producto productoActualizado = repositorio.updateProducto(id, producto);
            return ResponseEntity.ok(productoActualizado);
        } catch (DataAccessException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    //endpoint para eliminar un producto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProducto(@PathVariable String id) {
        try {
            repositorio.getProductoById(id);
        } catch (DataAccessException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }

        repositorio.deleteProducto(id);
        return ResponseEntity.noContent().build();
    }
}