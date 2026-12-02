package mx.tecnm.piedad.apiEcommerce.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;
import mx.tecnm.piedad.apiEcommerce.DTO.Producto;

public class ProductoRowMapper implements RowMapper<Producto>{
    
    @Override
    public Producto mapRow(ResultSet rs, int rowNum) throws SQLException {
        String id = rs.getString("id");
        String nombre = rs.getString("nombre");
        String descripcion = rs.getString("descripcion");
        double precio = rs.getDouble("precio");
        String color = rs.getString("color");
        String sku = rs.getString("sku");
        String marca = rs.getString("marca");
        double peso = rs.getDouble("peso");
        double alto = rs.getDouble("alto");
        double ancho = rs.getDouble("ancho");
        double profundidad = rs.getDouble("profundidad");
        String categoriasId = rs.getString("categorias_id");
        boolean activo = rs.getBoolean("activo");

        return new Producto(id, nombre, descripcion, precio, color, sku, marca, peso, alto, ancho, profundidad, categoriasId, activo);
    }
}
