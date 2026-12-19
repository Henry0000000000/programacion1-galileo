
package com.mycompany.programacion1_galileo;

public interface Mostrable {
    public String SEPARADOR = "--------------------";
    
    public void mostrarDatos();
    
    public default void mostrarConSeparador() {
        mostrarDatos();
        System.out.println(SEPARADOR);
    }
}
