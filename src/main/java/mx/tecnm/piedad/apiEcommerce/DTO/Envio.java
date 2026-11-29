package mx.tecnm.piedad.apiEcommerce.DTO;

public class Envio {
    private String id;
    private String fechaEntrega;
    private String fecha;
    private String estado;
    private String numeroSeguimiento;
    private String domiciliosId;
    private String pedidosId;

    public Envio(String id, String fechaEntrega, String fecha, String estado, String numeroSeguimiento, String domiciliosId, String pedidosId) {
        this.id = id;
        this.fechaEntrega = fechaEntrega;
        this.fecha = fecha;
        this.estado = estado;
        this.numeroSeguimiento = numeroSeguimiento;
        this.domiciliosId = domiciliosId;
        this.pedidosId = pedidosId;
    }

    //Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(String fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNumeroSeguimiento() {
        return numeroSeguimiento;
    }

    public void setNumeroSeguimiento(String numeroSeguimiento) {
        this.numeroSeguimiento = numeroSeguimiento;
    }

    public String getDomiciliosId() {
        return domiciliosId;
    }

    public void setDomiciliosId(String domiciliosId) {
        this.domiciliosId = domiciliosId;
    }

    public String getPedidosId() {
        return pedidosId;
    }

    public void setPedidosId(String pedidosId) {
        this.pedidosId = pedidosId;
    }
}
