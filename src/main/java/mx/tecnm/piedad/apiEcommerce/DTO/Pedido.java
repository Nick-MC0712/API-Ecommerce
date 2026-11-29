package mx.tecnm.piedad.apiEcommerce.DTO;

public class Pedido {
    private String id;
    private String fecha;
    private String numero;
    private double importeProductos;
    private double importeEnvio;
    private String usuarioId;
    private String metodosPagoId;
    private String fechaHoraPago;
    private double importeIva;
    private double total;

    public Pedido(String id, String fecha, String numero, double importeProductos, double importeEnvio, String usuariosId, String metodosPagoId, String fechaHoraPago, double importeIva, double total){
        this.id = id;
        this.fecha = fecha;
        this.numero = numero;
        this.importeProductos = importeProductos;
        this.importeEnvio = importeEnvio;
        this.usuarioId = usuariosId;
        this.metodosPagoId = metodosPagoId;
        this.fechaHoraPago = fechaHoraPago;
        this.importeIva = importeIva;
        this.total = total;
    }

    //Getters and Setters
    public String getId(){
        return id;
    }
    public void setId(String id){
        this.id = id;
    }

    public String getFecha(){
        return fecha;
    }
    public void setFecha(String fecha){
        this.fecha = fecha;
    }

    public String getNumero(){
        return numero;
    }
    public void setNumero(String numero){
        this.numero = numero;
    }

    public double getImporteProductos(){
        return importeProductos;
    }
    public void setImporteProductos(double importeProductos){
        this.importeProductos = importeProductos;
    }

    public double getImporteEnvio(){
        return importeEnvio;
    }
    public void setImporteEnvio (double importeEnvio){
        this.importeEnvio = importeEnvio;
    }

    public String getUsuariosId(){
        return usuarioId;
    }
    public void setUsuariosId(String usuariosId){
        this.usuarioId = usuariosId;
    }

    public String getMetodosPagoId(){
        return metodosPagoId;
    }
    public void setMetodosPagoId(String metodosPagoId){
        this.metodosPagoId = metodosPagoId;
    }

    public String getFechaHoraPago(){
        return fechaHoraPago;
    }
    public void setFechaHoraPago(String fechaHoraPago){
        this.fechaHoraPago = fechaHoraPago;
    }

    public double getImporteIva(){
        return importeIva;
    }
    public void setImporteIva(double importeIva){
        this.importeIva = importeIva;
    }

    public double getTotal(){
        return total;
    }
    public void seTotal(double total){
        this.total = total;
    }
}
