
package com.mycompany.carritodecompras.Registros;


public record Producto(int id, String nombre, double precio) {
    public Producto{
        if(precio<0){
            System.out.println("No existen precios negativos");
        }
    }
}
