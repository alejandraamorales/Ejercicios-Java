/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ProyectoChampions;
import java.io.*;
import java.util.Arrays;
/**
 *
 * @author Ale
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            BufferedReader bR = new BufferedReader(new FileReader("Champion.txt"));
            String[] array = new String[4];
            String line = " ";
            line = bR.readLine();
            int cont = 0;
            while (line != null) {
                System.out.println(line);
                line = line.toUpperCase();
                array[cont] = line;
                cont++;
                line = bR.readLine();
            }
            System.out.println(" ");
            System.out.println(Arrays.toString(array));
            bR.close();

            FileWriter fw = new FileWriter("Champion.txt");
            BufferedWriter bw = new BufferedWriter(fw);
            for (int i = 0; i < array.length; i++) {
                bw.write(array[i]);
                bw.newLine();
            }
            bw.close();

        } catch (Exception e) {
            System.out.println("error");
        }

    }
    
}
