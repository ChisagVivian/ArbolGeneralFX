/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.arbolgeneral.model;

/**
 *
 * @author Usuario
 */
public class Nodo<P> {
     public P valor;
    public Nodo<P> izquierdo;
    public Nodo<P> derecho;

    public Nodo(P valor) {
        this.valor = valor;
    }
}
