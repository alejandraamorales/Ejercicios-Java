/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Insultos;

import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Alem
 */
public class MainInsultos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String frase;
        String [][] diccionario = new String [10][2];
        try{
            FileWriter fW = new FileWriter("input.txt");
            BufferedWriter bW = new BufferedWriter(fW);
            System.out.println("introduce una frase");
            frase=sc.nextLine();
            bW.write(frase);
            bW.close();
            
            FileReader fR = new FileReader ("insultos.txt");
            BufferedReader bR = new BufferedReader (fR);
            
            String linea = bR.readLine();
            int ej = 0;
            while(linea!=null){
                String palabras []= linea.split(":");
                diccionario[ej][0]=palabras [0];
                diccionario[ej][1]=palabras [1];
                ej++;
                linea = bR.readLine();
            }  
            
            for (int i = 0; i < diccionario.length; i++) {
                System.out.println(Arrays.toString(diccionario[i]));
            }
            bR.close();
            
            for (int i = 0; i < diccionario.length; i++) {
                frase=frase.replaceAll(diccionario [i][0], diccionario[i][1]);
            }
            System.out.println(frase);
            FileWriter fW2 = new FileWriter("output.txt");
            BufferedWriter bW2 = new BufferedWriter(fW2);
            bW2.write(frase);
            bW2.close();
            
            
        }catch(Exception e){
            System.out.println("error");
        }
        
    }
    
}
