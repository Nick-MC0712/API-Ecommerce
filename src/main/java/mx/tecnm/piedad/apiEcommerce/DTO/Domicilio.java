package mx.tecnm.piedad.apiEcommerce.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Domicilio(
        String id,
        String calle,
        String numero,
        String colonia,
        String cp,
        String estado,
        String ciudad,
        @JsonProperty("usuarios_id") String usuariosId) {
}
