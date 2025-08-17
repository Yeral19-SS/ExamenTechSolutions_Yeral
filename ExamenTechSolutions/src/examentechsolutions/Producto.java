/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examentechsolutions;

/**
 *
 * @author Personalç
 */
public class Producto {
 private String codigo, nombreProducto;
    private int cantidadStock, precioUnitario;
    
     // Constructor con parámetros
    public Producto(String codigo, String nombreProducto, int cantidadStock,int precioUnitario ){
        this.codigo = codigo;
        this.nombreProducto = nombreProducto;
        this.cantidadStock = cantidadStock;
        this.precioUnitario = precioUnitario;
    }
    
    // Constructor vacío (con valores por defecto)
    public Producto() {
        this.codigo = "";
        this.nombreProducto = "";
        this.cantidadStock = 0;
        this.precioUnitario = 0;
    }

    //Metodos get y set
    public String getCodigo(){
        return codigo;
    }
    
    public void setCodigo(String codigo){
        this.codigo = codigo;
    }
    
    public String getNombreProducto(){
        return nombreProducto;
    }
    
    public void setNombreProducto(String nombreProducto){
        this.nombreProducto = nombreProducto;
    }
    
    public int getCantidadStock(){
        return cantidadStock;
    }
    
    public void setCantidadStock(){
        this.cantidadStock = cantidadStock;
    }
    public int getPrecioUnitario(){
        return precioUnitario;
    }
    
    public void setPrecio(){
        this.cantidadStock = cantidadStock;
    }
    
    // Método para mostrar el producto en texto (útil al listar)
    public String toString() {
    return codigo + " - " + nombreProducto + " | Cantidad: " + cantidadStock + " | Precio: " + precioUnitario;
    }    
}
