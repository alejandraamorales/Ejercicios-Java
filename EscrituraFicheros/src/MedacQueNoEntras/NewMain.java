/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MedacQueNoEntras;

import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Ale
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner (System.in);
        int menu;
        FileWriter fW = new FileWriter("entrada.txt");
        BufferedWriter bW = new BufferedWriter(fW);
        FileWriter fW2 = new FileWriter("error.txt");
        BufferedWriter bW2 = new BufferedWriter(fW2);
                
        do {
            System.out.println("1. Quiero entrada  2. Salir");
            menu = sc.nextInt();
            switch (menu) {
                case 1:
                    System.out.println("Introduce tu nombre");
                    String nombre = sc.next();
                    try{
                    System.out.println("Introduce tu edad");
                    int edad = sc.nextInt();
                    Persona p = new Persona (nombre , edad);
                    bW.write(p.toString());
                    bW.newLine();
                }catch(InputMismatchException e){
                    System.out.println("Error cualquiera");
                    bW2.write("Error");
                    bW2.newLine();
                }catch(MenorDeEdad e ){
                    System.out.println("Un menor no puede entrar");
                    bW2.write(e.getMessage());
                    bW2.newLine();
                }
                    break;
                case 2:
                    System.out.println("saliendo...");
                    menu=3;
                    break;
                default:
            }
            
        } while (menu==1||menu==2);
        bW.close();
        bW2.close();
    }
    
}
