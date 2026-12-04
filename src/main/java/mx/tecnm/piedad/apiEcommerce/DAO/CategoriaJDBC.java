package mx.tecnm.piedad.apiEcommerce.DAO;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import mx.tecnm.piedad.apiEcommerce.DTO.Categoria;
import mx.tecnm.piedad.apiEcommerce.util.Db;

@Repository
public class CategoriaJDBC {

    private static final String COLUMNAS = "id, nombre";

    private final JdbcTemplate conexionDB;

    public CategoriaJDBC(JdbcTemplate conexionDB) {
        this.conexionDB = conexionDB;
    }

    public List<Categoria> getCategorias() {
        String sql = "SELECT " + COLUMNAS + " FROM categorias WHERE activo = TRUE";
        return conexionDB.query(sql, new CategoriaRowMapper());
    }

    public Optional<Categoria> getCategoriaById(String id) {
        String sql = "SELECT " + COLUMNAS + " FROM categorias WHERE id = ? AND activo = TRUE";
        return conexionDB.query(sql, new CategoriaRowMapper(), Db.uuid(id))
                .stream().findFirst();
    }

    public Categoria createCategoria(Categoria c) {
        UUID id = UUID.randomUUID();
        String sql = "INSERT INTO categorias (" + COLUMNAS + ") VALUES (?, ?)";
        conexionDB.update(sql, id, c.getNombre());
        return new Categoria(id.toString(), c.getNombre());
    }

    public Categoria updateCategoria(String id, Categoria categoria) {
    String sql = "UPDATE categorias SET nombre = ? WHERE id = ? AND activo = TRUE";
    conexionDB.update(sql, categoria.getNombre(), Db.uuid(id));
    return new Categoria(id, categoria.getNombre());
    }

    public void deleteCategoria(String id) {
        String sql = "UPDATE categorias SET activo = false WHERE id = ? AND activo =  TRUE";
        conexionDB.update(sql, Db.uuid(id));
    }
}
