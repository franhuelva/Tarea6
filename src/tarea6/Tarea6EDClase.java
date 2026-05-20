/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tarea6;

/**
 *
 * @author fran
 */
public class Tarea6EDClase {
    public void aplicarDescuento(double precioProducto, int numProductos){     double total;
    if(numProductos>3)
        precioProducto-=5;
            if (numProductos!=0){
            total = precioProducto*Descuento_mayor;
            mostrarResultado(total);
        }else {
            total = precioProducto*Descuento_menor;
            mostrarResultado(total);
        }   

    }

    public void mostrarResultado(double total) {
        System.out.println("El total a pagar es:"+total);
        System.out.println("Enviado");
    }
    public static final double Descuento_menor = 0.95;
    public static final double Descuento_mayor = 0.8;
    
}
