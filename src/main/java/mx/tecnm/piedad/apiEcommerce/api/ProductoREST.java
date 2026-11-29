package mx.tecnm.piedad.apiEcommerce.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import mx.tecnm.piedad.apiEcommerce.DAO.ProductoJDBC;
import mx.tecnm.piedad.apiEcommerce.DTO.Producto;

@RestController 
@RequestMapping ("/api/productos")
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
    @GetMapping ("/{id}")
    public Producto getProductoById(@PathVariable String id){
        return repositorio.getProductoById(id);
    }

    //endpoint para crear un nuevo producto
    @PostMapping
    public Producto createProducto(@RequestBody Producto producto){
        Producto productoCreado = repositorio.createProducto(producto);
        return productoCreado;
    }
}
