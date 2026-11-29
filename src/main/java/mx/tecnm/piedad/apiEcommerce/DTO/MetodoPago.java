package mx.tecnm.piedad.apiEcommerce.DTO;

import java.math.BigDecimal;

public class MetodoPago {
    private String id;
    private String nombre;
    private BigDecimal comision;

    public MetodoPago() {
    }

    public MetodoPago(String id, String nombre, BigDecimal comision) {
        this.id = id;
        this.nombre = nombre;
        this.comision = comision;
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

    public BigDecimal getComision() {
        return comision;
    }

    public void setComision(BigDecimal comision) {
        this.comision = comision;
    }
}
