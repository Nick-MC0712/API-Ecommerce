package mx.tecnm.piedad.apiEcommerce.DAO;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import mx.tecnm.piedad.apiEcommerce.DTO.Producto;

@Repository 
public class ProductoJDBC {
    @Autowired 
    //Inyeccón de dependencias
    private JdbcTemplate conexionDB;
    private String sql;

    //Recuperar todos los productos
    public List<Producto> getProductos(){
        sql = "SELECT * FROM productos WHERE activo = TRUE";
        return conexionDB.query(sql, new ProductoRowMapper());
    }

    public Producto getProductoById(String id) {
        sql = "SELECT * FROM productos WHERE id = ?";
        return conexionDB.queryForObject(sql, new ProductoRowMapper(), UUID.fromString(id));
    }

    public Producto createProducto(Producto producto) {
        UUID id = UUID.randomUUID();
        UUID categoriasId = UUID.fromString(producto.getCategoriasId());
        sql = "INSERT INTO productos (id, nombre, precio, sku, color, marca, descripcion, peso, alto, ancho, profundidad, categorias_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        conexionDB.update(sql, id, producto.getNombre(), producto.getPrecio(), producto.getSku(), producto.getColor(), producto.getMarca(), producto.getDescripcion(), producto.getPeso(), producto.getAlto(), producto.getAncho(), producto.getProfundidad(), categoriasId);
        return new Producto(id.toString(), producto.getNombre(), producto.getDescripcion(), producto.getPrecio(), producto.getColor(), producto.getSku(), producto.getMarca(), producto.getPeso(), producto.getAlto(), producto.getAncho(), producto.getProfundidad(), producto.getCategoriasId());
    }

    public Producto updateProducto(String id, Producto producto) {
        UUID uuid = UUID.fromString(id);
        UUID categoriasId = UUID.fromString(producto.getCategoriasId());
        sql = "UPDATE productos SET nombre = ?, precio = ?, sku = ?, color = ?, marca = ?, descripcion = ?, peso = ?, alto = ?, ancho = ?, profundidad = ?, categorias_id = ? WHERE id = ?";
        conexionDB.update(
            sql,
            producto.getNombre(),
            producto.getPrecio(),
            producto.getSku(),
            producto.getColor(),
            producto.getMarca(),
            producto.getDescripcion(),
            producto.getPeso(),
            producto.getAlto(),
            producto.getAncho(),
            producto.getProfundidad(),
            categoriasId,
            uuid
        );
        return new Producto(
            id,
            producto.getNombre(),
            producto.getDescripcion(),
            producto.getPrecio(),
            producto.getColor(),
            producto.getSku(),
            producto.getMarca(),
            producto.getPeso(),
            producto.getAlto(),
            producto.getAncho(),
            producto.getProfundidad(),
            producto.getCategoriasId()
        );
    }

    public void deleteProducto(String id){
        String sql = "UPDATE productos SET activo = false where id=?";
        conexionDB.update(sql,UUID.fromString(id));
    }
}
