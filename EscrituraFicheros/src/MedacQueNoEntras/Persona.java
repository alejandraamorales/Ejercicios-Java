/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MedacQueNoEntras;

/**
 *
 * @author Ale
 */
public class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) throws Exception {
        this.nombre = nombre;
        if (edad>=18) {
            this.edad = edad;
        }else{
            throw new MenorDeEdad ("La persona tiene que tener +18");
        }
        
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "nombre= " + nombre + ", edad= " + edad;
    }

    
}
