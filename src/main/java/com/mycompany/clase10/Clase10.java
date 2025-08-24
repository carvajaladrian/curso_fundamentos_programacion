/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.clase10;

/**
 *
 * @author DELL
 */
public class Clase10 {

    public static void main(String[] args) {
        double [][]matriz = {
            {1.4, 2.8, 5.6},
            {3.5, 7.1, 8.2},
        };
        double suma = 0.0;
        for ( int x=0; x  <matriz.length;x++){
           for ( int y=0; y <matriz.length;y++){
               suma += matriz[x][y];
            } 
        }
        System.out.println("La suma de los elementos de la matriz es: " + suma);
    }
}
