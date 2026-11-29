package mx.tecnm.piedad.apiEcommerce.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Domicilio {
    private String id;
    private String calle;
    private String numero;
    private String colonia;
    private String cp;
    private String estado;
    private String ciudad;
    @JsonProperty("usuarios_id")
    private String usuariosId;

    public Domicilio() {
    }

    public Domicilio(String id, String calle, String numero, String colonia, String cp, String estado, String ciudad, String usuariosId) {
        this.id = id;
        this.calle = calle;
        this.numero = numero;
        this.colonia = colonia;
        this.cp = cp;
        this.estado = estado;
        this.ciudad = ciudad;
        this.usuariosId = usuariosId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getColonia() {
        return colonia;
    }

    public void setColonia(String colonia) {
        this.colonia = colonia;
    }

    public String getCp() {
        return cp;
    }

    public void setCp(String cp) {
        this.cp = cp;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getUsuariosId() {
        return usuariosId;
    }

    public void setUsuariosId(String usuariosId) {
        this.usuariosId = usuariosId;
    }
}
