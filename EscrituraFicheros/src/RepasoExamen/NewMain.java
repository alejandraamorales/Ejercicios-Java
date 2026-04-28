/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package RepasoExamen;

import java.io.*;
import java.util.Scanner;

/**
 *
 * @author Ale
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int resp=0;
        int valor;
        
        do {
            System.out.println("1.Configuracion de alerta  2.Anadir producto  "
                    + "3.Ver inventario  4.Generar informe de reposicion  5.Salir");
            resp=sc.nextInt();
            switch (resp) {
                case 1: //configuracion de alerta
                    valor = leerArchivo("stock_minimo.txt");
                    System.out.println("valor: "+valor);
                    System.out.println("desea cambiar el valor? 1.SI  2.NO");
                    resp=sc.nextInt();
                    if (resp==1) {
                        cambiarValor();
                        System.out.println("valor cambiado");
                    }else{
                        System.out.println("okey, no cambiamos nada");
                    }
                    break;
                case 2: //Anadir producto 
                    
                    break;
                case 3: //Ver inventario
                    
                    break;
                case 4: //generar informe de reposicion
                    
                    break;
                default:
                    System.out.println("saliendo...");
            }
        } while (resp!=5);
    }

    private static int leerArchivo(String stock_minimotxt) {
        int stock = 0;
        try{
            BufferedReader bR = new BufferedReader (new FileReader ("stock_minimo.txt"));
            String aux = bR.readLine();
            if (aux!=null) {
                stock = Integer.parseInt(aux);
                return stock;
            }else{
                stock = 5;
            }
            
        }catch(IOException e){
            System.out.println("error de archivo");
        }
        return stock;
    }

    private static void cambiarValor() {
        int resp=0;
        String aux;
        Scanner sc = new Scanner (System.in);
        System.out.println("Que valor quiere poner?");
        resp=sc.nextInt();
        try{
            BufferedWriter bW = new BufferedWriter (new FileWriter ("stock_minimo.txt"));
            aux = String.valueOf(resp);
            bW.write(aux);
        }catch (IOException e){
            System.out.println("error de archivo");
        }
    }
    
}
