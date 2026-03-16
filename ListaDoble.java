public class ListaDoble {

    // ═══════════════════════════════════════════
    //  CLASE NODO
    // ═══════════════════════════════════════════
    static class Nodo {
        int dato;
        Nodo siguiente;
        Nodo anterior;

        Nodo(int d) {
            dato      = d;
            siguiente = null;
            anterior  = null;
        }
    }

    Nodo cabeza = null;

    // ═══════════════════════════════════════════
    //  1. INSERTAR AL INICIO
    // ═══════════════════════════════════════════
    void insertarAlInicio(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza          = nuevo;
        }
    }

    // ═══════════════════════════════════════════
    //  2. INSERTAR AL FINAL
    // ═══════════════════════════════════════════
    void insertarAlFinal(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) { cabeza = nuevo; return; }
        Nodo actual = cabeza;
        while (actual.siguiente != null)
            actual = actual.siguiente;
        actual.siguiente = nuevo;
        nuevo.anterior   = actual;
    }

    // ═══════════════════════════════════════════
    //  3. MOSTRAR NORMAL
    // ═══════════════════════════════════════════
    void mostrarNormal() {
        if (cabeza == null) { System.out.println("  Lista vacia"); return; }
        Nodo actual = cabeza;
        System.out.print("  NULL <-> ");
        while (actual != null) {
            System.out.print("[" + actual.dato + "]");
            if (actual.siguiente != null) System.out.print(" <-> ");
            actual = actual.siguiente;
        }
        System.out.println(" <-> NULL");
    }

    // ═══════════════════════════════════════════
    //  4. MOSTRAR INVERSO
    // ═══════════════════════════════════════════
    void mostrarInverso() {
        if (cabeza == null) { System.out.println("  Lista vacia"); return; }
        Nodo actual = cabeza;
        while (actual.siguiente != null)
            actual = actual.siguiente;
        System.out.print("  NULL <-> ");
        while (actual != null) {
            System.out.print("[" + actual.dato + "]");
            if (actual.anterior != null) System.out.print(" <-> ");
            actual = actual.anterior;
        }
        System.out.println(" <-> NULL");
    }

    // ═══════════════════════════════════════════
    //  5. ELIMINAR NODO
    // ═══════════════════════════════════════════
    void eliminarNodo(int dato) {
        Nodo actual = cabeza;
        while (actual != null && actual.dato != dato)
            actual = actual.siguiente;
        if (actual == null) {
            System.out.println("  ERROR: Nodo [" + dato + "] no encontrado.");
            return;
        }
        if (actual.anterior != null)
            actual.anterior.siguiente = actual.siguiente;
        else
            cabeza = actual.siguiente;
        if (actual.siguiente != null)
            actual.siguiente.anterior = actual.anterior;
        System.out.println("  OK: Nodo [" + dato + "] eliminado.");
    }

    // ═══════════════════════════════════════════
    //  6. INSERTAR EN POSICION
    // ═══════════════════════════════════════════
    void insertarEnPosicion(int dato, int posicion) {
        if (posicion == 1) { insertarAlInicio(dato); return; }
        Nodo nuevo  = new Nodo(dato);
        Nodo actual = cabeza;
        int  cont   = 1;
        while (actual != null && cont < posicion - 1) {
            actual = actual.siguiente;
            cont++;
        }
        if (actual == null) {
            System.out.println("  ERROR: Posicion " + posicion + " fuera de rango.");
            return;
        }
        nuevo.siguiente = actual.siguiente;
        nuevo.anterior  = actual;
        if (actual.siguiente != null)
            actual.siguiente.anterior = nuevo;
        actual.siguiente = nuevo;
        System.out.println("  OK: [" + dato + "] insertado en posicion " + posicion + ".");
    }

    // ═══════════════════════════════════════════
    //  7. MODIFICAR POSICION
    // ═══════════════════════════════════════════
    void modificarPosicion(int posicion, int nuevoDato) {
        Nodo actual = cabeza;
        int  cont   = 1;
        while (actual != null && cont < posicion) {
            actual = actual.siguiente;
            cont++;
        }
        if (actual == null) {
            System.out.println("  ERROR: Posicion " + posicion + " fuera de rango.");
            return;
        }
        int viejo   = actual.dato;
        actual.dato = nuevoDato;
        System.out.println("  OK: Posicion " + posicion + " cambio [" + viejo + "] -> [" + nuevoDato + "]");
    }

    // ═══════════════════════════════════════════
    //  8. ORDENAR MAYOR A MENOR
    // ═══════════════════════════════════════════
    void ordenarMayorAMenor() {
        if (cabeza == null) return;
        boolean intercambio;
        do {
            intercambio = false;
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                if (actual.dato < actual.siguiente.dato) {
                    int temp              = actual.dato;
                    actual.dato           = actual.siguiente.dato;
                    actual.siguiente.dato = temp;
                    intercambio           = true;
                }
                actual = actual.siguiente;
            }
        } while (intercambio);
    }

    // ═══════════════════════════════════════════
    //  9. ORDENAR MENOR A MAYOR
    // ═══════════════════════════════════════════
    void ordenarMenorAMayor() {
        if (cabeza == null) return;
        boolean intercambio;
        do {
            intercambio = false;
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                if (actual.dato > actual.siguiente.dato) {
                    int temp              = actual.dato;
                    actual.dato           = actual.siguiente.dato;
                    actual.siguiente.dato = temp;
                    intercambio           = true;
                }
                actual = actual.siguiente;
            }
        } while (intercambio);
    }

    // ═══════════════════════════════════════════
    //  10. SUMA DE TODOS
    // ═══════════════════════════════════════════
    int sumarTodos() {
        int  suma   = 0;
        Nodo actual = cabeza;
        while (actual != null) {
            suma  += actual.dato;
            actual = actual.siguiente;
        }
        return suma;
    }

    // ═══════════════════════════════════════════
    //  11. INSERTAR DESPUES DE ELEMENTO
    // ═══════════════════════════════════════════
    void insertarDespuesDe(int buscado, int nuevoDato) {
        Nodo actual = cabeza;
        while (actual != null && actual.dato != buscado)
            actual = actual.siguiente;
        if (actual == null) {
            System.out.println("  ERROR: Elemento [" + buscado + "] no encontrado.");
            return;
        }
        Nodo nuevo      = new Nodo(nuevoDato);
        nuevo.siguiente = actual.siguiente;
        nuevo.anterior  = actual;
        if (actual.siguiente != null)
            actual.siguiente.anterior = nuevo;
        actual.siguiente = nuevo;
        System.out.println("  OK: [" + nuevoDato + "] insertado despues de [" + buscado + "].");
    }


    // ═══════════════════════════════════════════════════════════════════════
    //  M A I N
    // ═══════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {

        // ------------------------------------------------------------------
        //  CAPTURA 1 — Insertar al Inicio
        // ------------------------------------------------------------------
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   CAPTURA 1 — INSERTAR AL INICIO         ║");
        System.out.println("╚══════════════════════════════════════════╝");
        ListaDoble lista1 = new ListaDoble();
        System.out.println("\n  Insertando: 30, 20, 10, 5  (al inicio cada vez)");
        lista1.insertarAlInicio(30);
        lista1.insertarAlInicio(20);
        lista1.insertarAlInicio(10);
        lista1.insertarAlInicio(5);
        System.out.println("  Resultado:");
        lista1.mostrarNormal();

        // ------------------------------------------------------------------
        //  CAPTURA 2 — Insertar al Final
        // ------------------------------------------------------------------
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   CAPTURA 2 — INSERTAR AL FINAL          ║");
        System.out.println("╚══════════════════════════════════════════╝");
        ListaDoble lista2 = new ListaDoble();
        System.out.println("\n  Insertando: 5, 10, 20, 30  (al final cada vez)");
        lista2.insertarAlFinal(5);
        lista2.insertarAlFinal(10);
        lista2.insertarAlFinal(20);
        lista2.insertarAlFinal(30);
        System.out.println("  Resultado:");
        lista2.mostrarNormal();

        // ------------------------------------------------------------------
        //  CAPTURA 3 — Mostrar Normal e Inverso
        // ------------------------------------------------------------------
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   CAPTURA 3 — MOSTRAR NORMAL E INVERSO   ║");
        System.out.println("╚══════════════════════════════════════════╝");
        ListaDoble lista3 = new ListaDoble();
        lista3.insertarAlFinal(5);
        lista3.insertarAlFinal(10);
        lista3.insertarAlFinal(20);
        lista3.insertarAlFinal(30);
        System.out.println("\n  Forma Normal  (cabeza -> final):");
        lista3.mostrarNormal();
        System.out.println("\n  Forma Inversa (final -> cabeza):");
        lista3.mostrarInverso();

        // ------------------------------------------------------------------
        //  CAPTURA 4 — Eliminar Nodo
        // ------------------------------------------------------------------
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   CAPTURA 4 — ELIMINAR NODO              ║");
        System.out.println("╚══════════════════════════════════════════╝");
        ListaDoble lista4 = new ListaDoble();
        lista4.insertarAlFinal(5);
        lista4.insertarAlFinal(10);
        lista4.insertarAlFinal(20);
        lista4.insertarAlFinal(30);
        System.out.println("\n  Lista inicial:");
        lista4.mostrarNormal();
        System.out.println("\n  Eliminando nodo [10]:");
        lista4.eliminarNodo(10);
        lista4.mostrarNormal();
        System.out.println("\n  Eliminando nodo [5] (cabeza):");
        lista4.eliminarNodo(5);
        lista4.mostrarNormal();
        System.out.println("\n  Eliminando nodo [99] (no existe):");
        lista4.eliminarNodo(99);

        // ------------------------------------------------------------------
        //  CAPTURA 5 — Insertar en Posicion
        // ------------------------------------------------------------------
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   CAPTURA 5 — INSERTAR EN POSICION       ║");
        System.out.println("╚══════════════════════════════════════════╝");
        ListaDoble lista5 = new ListaDoble();
        lista5.insertarAlFinal(5);
        lista5.insertarAlFinal(10);
        lista5.insertarAlFinal(30);
        System.out.println("\n  Lista inicial:");
        lista5.mostrarNormal();
        System.out.println("\n  Insertando [15] en posicion 3:");
        lista5.insertarEnPosicion(15, 3);
        lista5.mostrarNormal();
        System.out.println("\n  Insertando [1] en posicion 1 (nuevo inicio):");
        lista5.insertarEnPosicion(1, 1);
        lista5.mostrarNormal();

        // ------------------------------------------------------------------
        //  CAPTURA 6 — Modificar Posicion
        // ------------------------------------------------------------------
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   CAPTURA 6 — MODIFICAR POSICION         ║");
        System.out.println("╚══════════════════════════════════════════╝");
        ListaDoble lista6 = new ListaDoble();
        lista6.insertarAlFinal(5);
        lista6.insertarAlFinal(10);
        lista6.insertarAlFinal(20);
        lista6.insertarAlFinal(30);
        System.out.println("\n  Lista inicial:");
        lista6.mostrarNormal();
        System.out.println("\n  Modificando posicion 2 a [99]:");
        lista6.modificarPosicion(2, 99);
        lista6.mostrarNormal();
        System.out.println("\n  Modificando posicion 4 a [77]:");
        lista6.modificarPosicion(4, 77);
        lista6.mostrarNormal();

        // ------------------------------------------------------------------
        //  CAPTURA 7 — Ordenar Mayor a Menor
        // ------------------------------------------------------------------
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   CAPTURA 7 — ORDENAR MAYOR A MENOR      ║");
        System.out.println("╚══════════════════════════════════════════╝");
        ListaDoble lista7 = new ListaDoble();
        lista7.insertarAlFinal(10);
        lista7.insertarAlFinal(5);
        lista7.insertarAlFinal(30);
        lista7.insertarAlFinal(20);
        lista7.insertarAlFinal(15);
        System.out.println("\n  Lista desordenada:");
        lista7.mostrarNormal();
        lista7.ordenarMayorAMenor();
        System.out.println("\n  Resultado Mayor a Menor:");
        lista7.mostrarNormal();

        // ------------------------------------------------------------------
        //  CAPTURA 8 — Ordenar Menor a Mayor
        // ------------------------------------------------------------------
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   CAPTURA 8 — ORDENAR MENOR A MAYOR      ║");
        System.out.println("╚══════════════════════════════════════════╝");
        ListaDoble lista8 = new ListaDoble();
        lista8.insertarAlFinal(40);
        lista8.insertarAlFinal(10);
        lista8.insertarAlFinal(25);
        lista8.insertarAlFinal(5);
        lista8.insertarAlFinal(33);
        System.out.println("\n  Lista desordenada:");
        lista8.mostrarNormal();
        lista8.ordenarMenorAMayor();
        System.out.println("\n  Resultado Menor a Mayor:");
        lista8.mostrarNormal();

        // ------------------------------------------------------------------
        //  CAPTURA 9 — Suma de Todos
        // ------------------------------------------------------------------
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   CAPTURA 9 — SUMA DE TODOS LOS NODOS    ║");
        System.out.println("╚══════════════════════════════════════════╝");
        ListaDoble lista9 = new ListaDoble();
        lista9.insertarAlFinal(5);
        lista9.insertarAlFinal(10);
        lista9.insertarAlFinal(20);
        lista9.insertarAlFinal(30);
        lista9.insertarAlFinal(15);
        System.out.println("\n  Lista:");
        lista9.mostrarNormal();
        int total = lista9.sumarTodos();
        System.out.println("  5 + 10 + 20 + 30 + 15 = " + total);

        // ------------------------------------------------------------------
        //  CAPTURA 10 — Insertar Despues de Elemento
        // ------------------------------------------------------------------
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   CAPTURA 10 — INSERTAR DESPUES DE       ║");
        System.out.println("╚══════════════════════════════════════════╝");
        ListaDoble lista10 = new ListaDoble();
        lista10.insertarAlFinal(5);
        lista10.insertarAlFinal(10);
        lista10.insertarAlFinal(30);
        System.out.println("\n  Lista inicial:");
        lista10.mostrarNormal();
        System.out.println("\n  Insertando [20] despues de [10]:");
        lista10.insertarDespuesDe(10, 20);
        lista10.mostrarNormal();
        System.out.println("\n  Insertando [35] despues de [30] (ultimo):");
        lista10.insertarDespuesDe(30, 35);
        lista10.mostrarNormal();
        System.out.println("\n  Insertando despues de [99] (no existe):");
        lista10.insertarDespuesDe(99, 100);

        // ------------------------------------------------------------------
        //  CAPTURA 11 — Lista Final Completa
        // ------------------------------------------------------------------
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   CAPTURA 11 — LISTA FINAL COMPLETA      ║");
        System.out.println("╚══════════════════════════════════════════╝");
        ListaDoble listaFinal = new ListaDoble();
        listaFinal.insertarAlFinal(5);
        listaFinal.insertarAlFinal(10);
        listaFinal.insertarAlFinal(20);
        listaFinal.insertarAlFinal(30);
        listaFinal.insertarEnPosicion(15, 3);
        listaFinal.insertarDespuesDe(20, 25);
        System.out.println("\n  Lista con todos los metodos aplicados:");
        listaFinal.mostrarNormal();
        System.out.println("\n  Inverso:");
        listaFinal.mostrarInverso();
        listaFinal.ordenarMenorAMayor();
        System.out.println("\n  Ordenada Menor a Mayor:");
        listaFinal.mostrarNormal();
        System.out.println("\n  Suma total = " + listaFinal.sumarTodos());
        System.out.println("\n  FIN DEL PROGRAMA");
    }
}
