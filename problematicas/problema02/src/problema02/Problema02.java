/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema02;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author SALASC
 */
public class Problema02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        int n = 1;
        String reporte = "";
        int resultado;

        while (n <= 10) {
            resultado = n * (n + 1);
            n = n + 1;
            reporte = String.format("%s%d\n", reporte, resultado);
        }

        System.out.print(reporte);
    }
}
