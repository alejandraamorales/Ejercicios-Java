/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package escrituraficheros;
import java.io.*;
/**
 *
 * @author Ale
 */
public class MainEscribir {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        File f = new File ("ejemplo2.txt");
        try{
            FileWriter fW = new FileWriter (f);    
            /*el true es para que al ejecutarlo     FileWriter fW = new FileWriter (f,true);  
            no lo sobreescriba, si no que despues d lo ya escrito lo ponga
            es decir, si esta en false (por defecto) y lo ejecutemos las veces que sea, 
            solo sale "ho", pero en true, escribe "ho" tantas veces como ejecutemos*/
//            fW.write('h');
//            fW.write('o');
            BufferedWriter bW = new BufferedWriter (fW);
            bW.write("hola");
            bW.newLine();
            bW.write("adios");
            
            bW.close();
            
            fW.close();
        }catch(Exception e){
            System.out.println("error");
        }
    }
    
}
