/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.arbolgeneral.model;

/**
 *
 * @author Usuario
 */
public class Persona implements Comparable<Persona>{
private String cedula;
    private String nombre;
    private int edad;

    public Persona(String cedula, String nombre, int edad) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getCedula() {
        return cedula;
    }

    public int compareTo(Persona o) {
        return this.cedula.compareTo(o.cedula);
    }

    @Override
    public String toString() {
        return cedula + "\n" + nombre;
    }    
}
