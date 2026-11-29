package mx.tecnm.piedad.apiEcommerce.DTO;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Usuario(
        String id,
        String nombre,
        String email,
        String telefono,
        String sexo,
        @JsonProperty("fecha_nacimiento") LocalDate fechaNacimiento,
        @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) String contrasena) {
}
