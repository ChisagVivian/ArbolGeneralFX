/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.arbolgeneral.model;

import java.util.ArrayList;
import java.util.List;

public class ArbolBinario<P extends Comparable<P>>{
 private Nodo<P> raiz;
    private List<P> ordenInsercion;

    public ArbolBinario() {
        this.raiz = null;
        this.ordenInsercion = new ArrayList<>();
    }

    public void insertar(P valor) {
        ordenInsercion.add(valor);
        raiz = insertarRec(raiz, valor);
    }

    private Nodo<P> insertarRec(Nodo<P> actual, P valor) {
        if (actual == null) return new Nodo<>(valor);

        int cmp = valor.compareTo(actual.valor);

        if (cmp < 0) {
            actual.izquierdo = insertarRec(actual.izquierdo, valor);
        } else if (cmp > 0) {
            actual.derecho = insertarRec(actual.derecho, valor);
        }
        return actual;
    }

    public Nodo<P> getRaiz() {
        return raiz;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    public List<P> getOrdenInsercion() {
        return new ArrayList<>(ordenInsercion);
    }

    public List<P> inordenLista() {
    List<P> r = new ArrayList<>();
    inordenListaRec(raiz, r);
    return r;
}

private void inordenListaRec(Nodo<P> n, List<P> r) {
    if (n == null) return;
    inordenListaRec(n.izquierdo, r);
    r.add(n.valor);
    inordenListaRec(n.derecho, r);
}

public List<P> preordenLista() {
    List<P> r = new ArrayList<>();
    preordenListaRec(raiz, r);
    return r;
}

private void preordenListaRec(Nodo<P> n, List<P> r) {
    if (n == null) return;
    r.add(n.valor);
    preordenListaRec(n.izquierdo, r);
    preordenListaRec(n.derecho, r);
}

public List<P> postordenLista() {
    List<P> r = new ArrayList<>();
    postordenListaRec(raiz, r);
    return r;
}

private void postordenListaRec(Nodo<P> n, List<P> r) {
    if (n == null) return;
    postordenListaRec(n.izquierdo, r);
    postordenListaRec(n.derecho, r);
    r.add(n.valor);
}


    public boolean buscar(P valor) {
        return buscarRec(raiz, valor);
    }

    private boolean buscarRec(Nodo<P> n, P valor) {
        if (n == null) return false;
        int cmp = valor.compareTo(n.valor);
        if (cmp == 0) return true;
        if (cmp < 0) return buscarRec(n.izquierdo, valor);
        return buscarRec(n.derecho, valor);
    }

    public int contarNodos() {
        return contarNodosRec(raiz);
    }

    private int contarNodosRec(Nodo<P> n) {
        if (n == null) return 0;
        return 1 + contarNodosRec(n.izquierdo)
                 + contarNodosRec(n.derecho);
    }

    public int altura() {
        return alturaRec(raiz);
    }

    private int alturaRec(Nodo<P> n) {
        if (n == null) return 0;
        return 1 + Math.max(
                alturaRec(n.izquierdo),
                alturaRec(n.derecho)
        );
    }    
}
