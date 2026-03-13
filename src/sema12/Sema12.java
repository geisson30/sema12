/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sema12;

import java.util.Scanner;

/**
 *
 * @author ediso
 */
public class Sema12 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         try (Scanner sc = new Scanner(System.in)) {
            int[][] asientos = new int[3][4];
            
            System.out.println("ingrese fila(0 a 2): ");
            int f = sc.nextInt ();
            
            System.out.print("Ingrese la columna (0 a 3): ");
            int c = sc.nextInt();
            
            asientos[f][c] = 1;
            
           
                System.out.println("\nEstado de la sala:");     
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    System.out.print(asientos[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
    }
   