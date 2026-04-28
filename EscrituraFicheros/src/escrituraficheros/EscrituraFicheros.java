/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package escrituraficheros;
import java.io.*;
import java.util.Scanner;
/**
 *
 * @author Ale
 */
public class EscrituraFicheros {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws FileNotFoundException, IOException {
        Scanner sc = new Scanner (System.in);
//        File dir = new File ("C:\\Users\\Ale\\Desktop");  //llamamos dir a la ruta de mi escritorio
//        File f = new File (dir,"prueba.txt"); buscamos en dir (mi escritorio) el archivo prueba
//        File f2 = new File (dir,"prueba2.txt");
//        System.out.println("f.exists(): "+f.exists());
//        System.out.println("f2.exists(): "+f2.exists());
//        System.out.println("f isFile: "+ f.isFile());
//        System.out.println("f2 isFile: "+ f2.isFile());
//        System.out.println("f isDirectory: "+f.isDirectory());
//        System.out.println("f2 isDirectory: "+f2.isDirectory());
//        
        File ff = new File ("ejemplo.txt");   //aqui no hace falta especificar en donde esta guardado porque esta en la carpeta del proyecto el archivo
        char letra;
        try{
            FileReader fR = new FileReader (ff);
            int num= fR.read();
            while(num!=-1){
                letra=(char)num;
                System.out.print(letra);
                num=fR.read();
            }
            System.out.println("");
            fR.close();
            BufferedReader bR = new BufferedReader (fR);    //este no puede existir si no hemos creado el FileReader
            String palabra= bR.readLine();
            while(palabra!=null){
                System.out.println(palabra);
                palabra= bR.readLine();
            }
            bR.close();
            
        }catch(IOException e){
                System.out.println("");
        }
        

        File ejemplo = new File("ejercicio1.txt");
        try {
            FileReader ej1 = new FileReader(ejemplo);
            BufferedReader ej2 = new BufferedReader(ej1);
            String palabrita = ej2.readLine();
            System.out.println(palabrita);
            System.out.println("introduce la letra a cambiar");
            char letrita = sc.next().charAt(0);
            System.out.println("introduce por cual la quieres cambiar");
            char cambio = sc.next().charAt(0);
            String palabra2 = palabrita.replace(letrita, cambio);
            System.out.println(palabra2);
            ej2.close();
            FileWriter fw = new FileWriter (ejemplo,true);
            BufferedWriter bw = new BufferedWriter (fw);
            bw.newLine();
            bw.write(palabra2);
//            palabra2.split(":");  Separa en la linea desde donde hay :
            bw.close();
            fw.close();
        } catch (Exception e){
            System.out.println("error");
        }

    }
    
}
