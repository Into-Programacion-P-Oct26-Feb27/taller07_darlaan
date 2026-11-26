/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema01;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author SALASC
 */
public class Problema01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String nombre;
        String posicion;
        int edad;
        double estatura;
        String reporte = "Lista de jugadores\n";
        String listaEdades = "Lista de edades\n";
        boolean ciclo = true;
        int suma_edades = 0;
        double suma_estaturas = 0;
        double promedio_edades = 0;
        double promedio_estaturas = 0;
        int contador_edades = 0;
        int contador_estaturas = 0;
        int contador = 0;
        while (ciclo == true) {

            System.out.println("Ingrese nombre del jugador:");
            nombre = entrada.nextLine();

            System.out.println("Ingrese la posición del jugador: ");
            posicion = entrada.nextLine();

            System.out.println("Ingrese edad del jugador:");
            edad = entrada.nextInt();
            
            suma_edades = suma_edades + edad;
            contador_edades = contador_edades + 1;
            contador = contador + 1;
            
            System.out.println("Ingrese estatura del jugador:");
            estatura = entrada.nextDouble();
            suma_estaturas = suma_estaturas + estatura;
            contador_estaturas = contador_estaturas + 1;
            entrada.nextLine();

            reporte = String.format("%s%d. %s-%s-, edad %d, estatura %.2f\n",
                    reporte, contador, nombre, posicion, edad, estatura);

            String salir;

            listaEdades = String.format("%s%d\n", listaEdades, edad);
            System.out.println("Desea salir del ciclo, ingrese si");
            salir = entrada.nextLine();

            if (salir.equals("si")) {
                ciclo = false;
            }
            
            promedio_edades = suma_edades / contador_edades;
            promedio_estaturas = suma_estaturas / contador_estaturas;
           
        }
        
        System.out.printf("%s\n%sPromedio de edades: %.2f\n"
                + "Promedio de estaturas: %.2f\n", reporte, listaEdades, 
                promedio_edades, promedio_estaturas);
    }

}
