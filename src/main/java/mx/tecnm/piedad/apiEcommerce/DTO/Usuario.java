package mx.tecnm.piedad.apiEcommerce.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;

public class Usuario {
    private String id;
    private String nombre;
    private String email;
    private String telefono;
    private String sexo;
    @JsonProperty("fecha_nacimiento")
    private LocalDate fechaNacimiento;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String contrasena;

    public Usuario() {
    }

    public Usuario(String id, String nombre, String email, String telefono, String sexo, LocalDate fechaNacimiento, String contrasena) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.sexo = sexo;
        this.fechaNacimiento = fechaNacimiento;
        this.contrasena = contrasena;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
