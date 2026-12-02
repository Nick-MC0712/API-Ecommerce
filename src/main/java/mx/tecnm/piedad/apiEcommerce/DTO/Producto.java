package mx.tecnm.piedad.apiEcommerce.DTO;

public class Producto {
    private String id;
    private String nombre;
    private String descripcion;
    private double precio;
    private String color;
    private String sku;
    private String marca;
    private double peso;
    private double alto;
    private double ancho;
    private double profundidad;
    private String categoriasId;
    private boolean activo;


    public Producto(String id, String nombre, String descripcion, double precio, String color, String sku, String marca, double peso, double alto, double ancho, double profundidad, String categoriasId, boolean activo){
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.color = color;
        this.sku = sku;
        this.marca = marca;
        this.peso = peso;
        this.alto = alto;
        this.ancho = ancho;
        this.profundidad = profundidad;
        this.categoriasId = categoriasId;
        this.activo = activo;
    }
    
    //Getters y setters
    public String getId(){
        return id;
    }
    public void setId(String id){
        this.id = id;
    }

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getDescripcion(){
        return descripcion;
    }
    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public double getPrecio(){
        return precio;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }

    public String getColor(){
        return color;
    }
    public void setColor(String color){
        this.color = color;
    }

    public String getSku(){
        return sku;
    }
    public void setSku(String sku){
        this.sku = sku;
    }

    public String getMarca(){
        return marca;
    }
    public void setMarca(String marca){
        this.marca = marca;
    }

    public double getPeso(){
        return peso;
    }
    public void setPeso(double peso){
        this.peso = peso;
    }

    public double getAlto(){
        return alto;
    }
    public void setAlto(double alto){
        this.alto = alto;
    }

    public double getAncho(){
        return ancho;
    }
    public void setAncho(double ancho){
        this.ancho = ancho;
    }

    public double getProfundidad(){
        return profundidad;
    }
    public void setProfundidad(double profundidad){
        this.profundidad = profundidad;
    }

    public String getCategoriasId(){
        return categoriasId;
    }
    public void setCategoriasId(String categoriasId){
        this.categoriasId = categoriasId;
    }

    public boolean getActivo(){
        return activo;
    }
    public void setActivo(boolean activo){
        this.activo = activo;
    }
}
