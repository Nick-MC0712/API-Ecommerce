package mx.tecnm.piedad.apiEcommerce.DTO;

public class DetalleCarrito {
    private String id;
    private int cantidad;
    private double precio;
    private String productosId;
    private String usuariosId;

    public DetalleCarrito(String id, int cantidad, double precio, String productosId, String usuariosId) {
        this.id = id;
        this.cantidad = cantidad;
        this.precio = precio;
        this.productosId = productosId;
        this.usuariosId = usuariosId;
    }

    //Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getProductosId() {
        return productosId;
    }

    public void setProductosId(String productosId) {
        this.productosId = productosId;
    }

    public String getUsuariosId() {
        return usuariosId;
    }

    public void setUsuariosId(String usuariosId) {
        this.usuariosId = usuariosId;
    }
}
