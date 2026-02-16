public class Main {

    public static void main(String[] args) {

        ArbolProfundidad arbol = new ArbolProfundidad("Raiz", 3);

        Nodo a = new Nodo("A", 3);
        Nodo b = new Nodo("B", 3);

        arbol.raiz.agregarHijo(a);
        arbol.raiz.agregarHijo(b);

        a.agregarHijo(new Nodo("A1", 2));
        a.agregarHijo(new Nodo("A2", 2));

        System.out.println("Recorrido en profundidad:");
        arbol.recorridoProfundidad(arbol.raiz);
    }
}
