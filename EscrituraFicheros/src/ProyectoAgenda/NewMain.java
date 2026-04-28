/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ProyectoAgenda;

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
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int resp = 0;
        int size;

        do {
            System.out.println("1.Ajustes  2.Insertar contacto  3.Ver contacto  4.Mayuscula  5.Salir");
            resp = sc.nextInt();

            switch (resp) {
                case 1:
                    size = leer();
                    System.out.println("El size es: " + size);
                    System.out.println("quieres cambiar el size?  1.Si 2.No");
                    int respCase1 = sc.nextInt();
                    switch (respCase1) {
                        case 1:
                            System.out.println("Introduce valor");
                            size = sc.nextInt();
                            String textoSize = String.valueOf(size);
                            escribir("setup.txt", textoSize);
                            break;
                        case 2:
                            System.out.println("okey, pues no cambiamos nada");
                    }
                    break;
                case 2:
                    int num = leer();
                    if (num <= 0) {
                        System.out.println("Ve a ajustes y aumenta el size");
                    } else {
                        int linea = contarLineas();
                        if (linea >= num) {
                            System.out.println("la agenda esta llena");
                        } else {
                            System.out.println("Introduce el nombre");
                            String nombre = sc.next();
                            System.out.println("Introduce el telefono");
                            int telefono = sc.nextInt();
                            Persona p = new Persona(nombre, telefono);
                            escribir("agenda.txt", p.toString());
                        }

                    }
                    break;
                case 3:
                    leerAgenda();
                    break;
                case 4:
                    try{
                        BufferedReader bR = new BufferedReader (new FileReader("agenda.txt"));
                        BufferedWriter bW = new BufferedWriter(new FileWriter("agendaMayuscula.txt"));
                        String linea = bR.readLine();
                        while(linea!=null){
                            bW.write(linea.toUpperCase());
                            bW.newLine();
                            linea = bR.readLine();
                        }
                        bR.close();
                        bW.close();
                    }catch (IOException e){
                        System.out.println("error de archivo");
                    }
                    break;
                default:
                    System.out.println("saliendo...");
            }
        } while (resp != 5);
    }

    private static int leer() throws IOException {
        Scanner sc = new Scanner(System.in);
        int num = 0;
        try {
            BufferedReader bR = new BufferedReader(new FileReader("setup.txt"));
            String aux = bR.readLine();
            num = Integer.parseInt(aux);  //Convertir de String a int
        } catch (IOException e) {
            System.out.println("error de archivo");
        }
        return num;

    }

    private static void escribir(String setuptxt, String textoSize) {
        try {
            BufferedWriter bW = new BufferedWriter(new FileWriter(setuptxt,true));
            bW.write(textoSize);
            bW.newLine();
            bW.close();
        } catch (IOException e) {
            System.out.println("error de archivo");
        }
    }

    private static int contarLineas() {
        int linea = 0;
        try {
            BufferedReader bR = new BufferedReader(new FileReader("agenda.txt"));
            String aux = bR.readLine();
            while (aux != null) {
                linea++;
                aux = bR.readLine();
            }
            bR.close();
        } catch (IOException e) {
            System.out.println("error de archivo");
        }
        return linea;
    }

    private static void leerAgenda() {
        try{
            BufferedReader bR = new BufferedReader (new FileReader ("agenda.txt"));
            String aux = bR.readLine();
            while (aux != null) {
                System.out.println(aux);
                aux = bR.readLine();
            }
            bR.close();
        }catch(IOException e){
            System.out.println("error de archivo1");
        }
        
    }

}

