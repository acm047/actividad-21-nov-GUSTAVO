/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio21nov;

/**
 *
 * @author Formacion
 */
public class App {

    public static void main(String[] args) {
        String texto = "hola mundo";
        String invertir = "";
        
for (int i = texto.length()-1; i >0; i--){
    invertir += texto.charAt(i);
}
    System.out.print (invertir);
            
            }
}
        