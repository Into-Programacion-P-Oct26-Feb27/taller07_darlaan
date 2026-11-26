/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema04;

/**
 *
 * @author SALASC
 */
public class Problema04 {

    /** 
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String reporte = "";
        double resultado = 0;
        int posicion = 1;
        int denominador = 1;

        while (denominador <= 15) {

            if (posicion % 2 == 1) {
                
                resultado = resultado + 1.0 / denominador;
                if (posicion == 1) {
                    reporte = String.format("%s%d", reporte, 1);
                } else {
                    reporte = String.format("%s + 1/%d", reporte, denominador);
                }
            } else {
                
                resultado = resultado - 1.0 / denominador;
                reporte = String.format("%s - 1/%d", reporte, denominador);
            }

            posicion = posicion + 1;
            denominador = denominador + 2;
        }

        System.out.printf("%s\nResultado: %.4f\n", reporte, resultado);
    }
}