public class ArbolProfundidad {

    Nodo raiz;

    public ArbolProfundidad(String valorRaiz, int maxHijos) {
        raiz = new Nodo(valorRaiz, maxHijos);
    }

    // Recorrido en profundidad (Preorden)
    public void recorridoProfundidad(Nodo nodo) {
        if (nodo == null) return;

        System.out.print(nodo.valor + " ");

        for (int i = 0; i < nodo.cantidadHijos; i++) {
            recorridoProfundidad(nodo.hijos[i]);
        }
    }
}
