package arbolbinario;

import java.util.ArrayList;
import java.util.List;

public class ArbolBinario<T> {

    private Nodo<T> raiz;

    public ArbolBinario() {
        this.raiz = null;
    }

    public ArbolBinario(T datoRaiz) {
        this.raiz = new Nodo<>(datoRaiz);
    }

    public ArbolBinario(T datoRaiz, ArbolBinario<T> arbolIzq, ArbolBinario<T> arbolDer) {
        this.raiz = new Nodo<>(datoRaiz);
        this.raiz.setIzquierdo(arbolIzq != null ? arbolIzq.raiz : null);
        this.raiz.setDerecho(arbolDer != null ? arbolDer.raiz : null);
    }

    public T getRootData() {
        if (raiz == null) {
            throw new IllegalStateException("El arbol esta vacio.");
        }
        return raiz.getDato();
    }

    public boolean empty() {
        return raiz == null;
    }

    public void clear() {
        raiz = null;
    }

    public int getHeight() {
        return getHeightRec(raiz);
    }

    private int getHeightRec(Nodo<T> nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + Math.max(getHeightRec(nodo.getIzquierdo()), getHeightRec(nodo.getDerecho()));
    }

    public int getNumberNodes() {
        return countNodes(raiz);
    }

    private int countNodes(Nodo<T> nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + countNodes(nodo.getIzquierdo()) + countNodes(nodo.getDerecho());
    }

    public List<T> getInOrderIterator() {
        List<T> lista = new ArrayList<>();
        inOrder(raiz, lista);
        return lista;
    }

    private void inOrder(Nodo<T> nodo, List<T> lista) {
        if (nodo != null) {
            inOrder(nodo.getIzquierdo(), lista);
            lista.add(nodo.getDato());
            inOrder(nodo.getDerecho(), lista);
        }
    }

    public List<T> getPreOrderIterator() {
        List<T> lista = new ArrayList<>();
        preOrder(raiz, lista);
        return lista;
    }

    private void preOrder(Nodo<T> nodo, List<T> lista) {
        if (nodo != null) {
            lista.add(nodo.getDato());
            preOrder(nodo.getIzquierdo(), lista);
            preOrder(nodo.getDerecho(), lista);
        }
    }

    public List<T> getPostOrderIterator() {
        List<T> lista = new ArrayList<>();
        postOrder(raiz, lista);
        return lista;
    }

    private void postOrder(Nodo<T> nodo, List<T> lista) {
        if (nodo != null) {
            postOrder(nodo.getIzquierdo(), lista);
            postOrder(nodo.getDerecho(), lista);
            lista.add(nodo.getDato());
        }
    }
    public boolean buscar(T dato) {
        return buscarRec(raiz, dato);
    }

    private boolean buscarRec(Nodo<T> nodo, T dato) {
        if (nodo == null) {
            return false;
        }
        if (nodo.getDato().equals(dato)) {
            return true;
        }
        return buscarRec(nodo.getIzquierdo(), dato) || buscarRec(nodo.getDerecho(), dato);
    }

    public void imprimirArbol() {
        imprimirArbolRec(raiz, "", true);
    }

    private void imprimirArbolRec(Nodo<T> nodo, String prefijo, boolean esUltimo) {
        if (nodo != null) {
            System.out.print(prefijo);
            System.out.print(esUltimo ? "└── " : "├── ");
            System.out.println(nodo.getDato());

            String nuevoPrefijo = prefijo + (esUltimo ? "    " : "│   ");
            boolean tieneIzquierdo = nodo.getIzquierdo() != null;
            boolean tieneDerecho = nodo.getDerecho() != null;

            if (tieneIzquierdo || tieneDerecho) {
                if (tieneIzquierdo) {
                    imprimirArbolRec(nodo.getIzquierdo(), nuevoPrefijo, !tieneDerecho);
                }
                if (tieneDerecho) {
                    imprimirArbolRec(nodo.getDerecho(), nuevoPrefijo, true);
                }
            }
        }
    }
}
