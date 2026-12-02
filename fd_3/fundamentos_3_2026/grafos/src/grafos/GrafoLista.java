/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package grafos;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class GrafoLista {
    ArrayList<Nodos> nodos;
    int numVertices;
    String [] vertices;
    int[][] matrizAdyacencia;
    public GrafoLista(String texto) {
        creaListaVertices(texto);
        agregaAristas(texto);
        
    }
    private void creaListaVertices(String texto) {
        String[] lineas = texto.split("\\R");
        nodos = new ArrayList<>();
        for (String linea : lineas) {
            String arista = linea.trim();
            if (arista.startsWith("{")) {
                arista = arista.substring(1).trim();
            }
            int etiqueta = arista.indexOf('[');
            if (etiqueta >= 0) {
                arista = arista.substring(0, etiqueta);
            }
            String[] extremos = arista.split("--", 2);
            if (extremos.length == 2) {
                agregarVertice(extremos[0].trim());
                agregarVertice(extremos[1].trim());
            }
        }
    }
    private void agregarVertice(String nombre) {
        for (Nodos nodo : nodos) {
            if (nodo.getNombre().equals(nombre)) {
                return; // El vértice ya existe
            }
        }
        nodos.add(new Nodos(nombre));
    }
    public void display() {
        for (Nodos nodo : nodos) {
            nodo.display();
        }
    }
    private void agregaAristas(String texto) {
        String[] lineas = texto.split("\\R");
        for (String linea : lineas) {
            String arista = linea.trim();
            if (arista.startsWith("{")) {
                arista = arista.substring(1).trim();
            }
            int etiqueta = arista.indexOf('[');
            int peso = 1;
            if (etiqueta >= 0) {
                String pesoStr = arista.substring(etiqueta + 7, arista.indexOf(']', etiqueta));
                pesoStr = pesoStr.replace("\"", "").trim();
                try {
                    peso = Integer.parseInt(pesoStr.trim());
                } catch (NumberFormatException e) {
                    System.out.println("Error al convertir el peso a entero: " + pesoStr);
                }
                arista = arista.substring(0, etiqueta);
            }
            String[] extremos = arista.split("--", 2);
            if (extremos.length == 2) {
                Nodos nodo1 = obtenerNodoporNombre(extremos[0].trim());//jjinkljnkj
                Nodos nodo2 = obtenerNodoporNombre(extremos[1].trim());//njkhnjnjk
                if (nodo1 != null && nodo2 != null) {
                    agregarAdyacente(nodo1, nodo2, peso);
                    agregarAdyacente(nodo2, nodo1, peso); // Para grafos no dirigidos
                }
            }
        }
    }
    private void agregarAdyacente(Nodos nodoOrigen, Nodos nodoDestino, int peso) {
        for (Nodos n : nodos) {
            if (n.getNombre().equals(nodoOrigen.getNombre())) {
                n.agregarAdyacente(nodoDestino, peso);
                return;
            }
        }
    }
    private int obtenerIndiceVertice(String vertice){
        for(int i=0; i< numVertices; i++){
            if(vertices[i].equals(vertice)){
                return i;
            }
        }
        return -1; //funciona como bool para los nombres 
    }
    
    private Nodos obtenerNodoporNombre(String nombre){
        for(Nodos nodo : nodos){
            if(nodo.getNombre().equals(nombre)){
                return nodo;
            }
        }
        return null; //null si no encuentra nodo 
    }
    private void reiniciarVisitados() {
        for (Nodos nodo : nodos) {
            nodo.setVisitado(false);
        }
    }
    
    public void DFS(String verticeInicial, String VerticeFinal){
        reiniciarVisitados();
        int numVertices = nodos.size();
        //boolean[] visitado = new boolean[numVertices];
        Nodos nodoInicial = obtenerNodoporNombre(verticeInicial);
        Nodos nodoFinal = obtenerNodoporNombre(VerticeFinal);
        if (nodoInicial == null || nodoFinal == null) {
            System.out.println("Uno o ambos vértices no existen en el grafo.");
            return;
        }
        System.out.println("Recorrido DFS desde " + verticeInicial + " hasta " + VerticeFinal + ":");
        java.util.Stack<Nodos> stack = new java.util.Stack<>();
        stack.push(nodoInicial);
        while (!stack.isEmpty()) {
            Nodos nodoActual= stack.pop();
            if (!nodoActual.isVisitado()) {
                nodoActual.setVisitado(true);
                System.out.print(nodoActual.getNombre()+" ");
                if(nodoActual.getNombre().equals(nodoFinal.getNombre())) {
                    System.out.println("\nSe ha alcanzado el vértice final.");
                    return; 
                }
            }
            for(Nodos vecino : nodoActual.getAdyacentes()){
               // Agregar vecinos no visitados al stack
            
                if (!vecino.isVisitado()) {
                    stack.push(vecino);
                } 
            }
        }
        System.out.println("\nNo se encontro un camino hacia el destino.");
    }
    public String caminoMasCorto(String verticeInicial, String verticeFinal) {
        /*
        int[] distancia = new int[numVertices];
        int[] anterior = new int[numVertices];
        boolean[] definitivo = new boolean[numVertices];
        java.util.Arrays.fill(distancia, Integer.MAX_VALUE);
        java.util.Arrays.fill(anterior, -1);
        distancia[inicio] = 0;

        for (int paso = 0; paso < numVertices; paso++) {
            int actual = -1;
            for (int i = 0; i < numVertices; i++) {
                if (!definitivo[i] && distancia[i] != Integer.MAX_VALUE
                        && (actual == -1 || distancia[i] < distancia[actual])) {
                    actual = i;
                }
            }
            if (actual == -1) {
                break; // Los vértices restantes son inalcanzables.
            }
            if (actual == destino) {
                break; // La distancia del destino ya es definitiva.
            }
            definitivo[actual] = true;

            for (int vecino = 0; vecino < numVertices; vecino++) {
                int peso = matrizAdyacencia[actual][vecino];
                if (peso > 0 && !definitivo[vecino]
                        && distancia[actual] <= Integer.MAX_VALUE - peso) {
                    int nuevaDistancia = distancia[actual] + peso;
                    if (nuevaDistancia < distancia[vecino]) {
                        distancia[vecino] = nuevaDistancia;
                        anterior[vecino] = actual;
                    }
                }
            }
        }

        if (distancia[destino] == Integer.MAX_VALUE) {
            return "No existe un camino entre " + verticeInicial + " y " + verticeFinal + ".";
        }

        java.util.LinkedList<String> camino = new java.util.LinkedList<>();
        for (int actual = destino; actual != -1; actual = anterior[actual]) {
            camino.addFirst(vertices[actual]);
        }
        return "Camino más corto: " + String.join(" -> ", camino)
                + " (costo total: " + distancia[destino] + ")";
*/
        reiniciarVisitados();
        Nodos nodoInicial = obtenerNodoporNombre(verticeInicial);
        Nodos nodoFinal = obtenerNodoporNombre(verticeFinal);

        if (nodoInicial == null || nodoFinal == null) {
            return "Uno o ambos vértices no existen en el grafo.";
        }

        Nodos[] anterior = new Nodos[nodos.size()];
        Queue<Nodos> queue = new LinkedList<>();

        queue.add(nodoInicial);
        nodoInicial.setVisitado(true);

        boolean encontrado = false;

        while (!queue.isEmpty()) {
            Nodos actual = queue.poll();

            if (actual.equals(nodoFinal)) {
                encontrado = true;
                break;
            }

            for (Nodos vecino : actual.getAdyacentes()) {
                if (!vecino.isVisitado()) {
                    vecino.setVisitado(true); 
                    anterior[nodos.indexOf(vecino)] = actual;
                    queue.add(vecino);
                }
            }
        }

        if (!encontrado) {
            return "No existe un camino entre " + verticeInicial + " y " + verticeFinal + ".";
        }
 
        LinkedList<String> camino = new LinkedList<>();
        Nodos paso = nodoFinal;
        while (paso != null) {
            camino.addFirst(paso.getNombre());
            paso = anterior[nodos.indexOf(paso)];
        }

        return "Camino mas corto (en numero de aristas): " + String.join(" -> ", camino);
    }

    public void BFS(String verticeInicial, String VerticeFinal){
        // Implementación del recorrido Breadth-First Search (BFS)
        //boolean[] visitado = new boolean[numVertices];
        reiniciarVisitados();
        Nodos nodoInicial = obtenerNodoporNombre(verticeInicial);
        Nodos nodoFinal = obtenerNodoporNombre(VerticeFinal);
        if (nodoInicial == null || nodoFinal == null) {
            System.out.println("Uno o ambos vertices no existen en el grafo.");
            return;
        }
        System.out.println("Recorrido BFS desde " + verticeInicial + " hasta " + VerticeFinal + ":");
        java.util.Queue<Nodos> queue = new java.util.LinkedList<>();
        queue.add(nodoInicial); 
        nodoInicial.setVisitado(true);
        while (!queue.isEmpty()) {
            Nodos nodoActual = queue.poll();
            System.out.print(nodoActual.getNombre() + " ");
            if (nodoActual.getNombre().equals(nodoFinal.getNombre())) {
                System.out.println("\nSe ha alcanzado el vertice final.");
                return;
            }

            for (Nodos vecino : nodoActual.getAdyacentes()) {
                if (!vecino.isVisitado()) {
                    vecino.setVisitado(true);
                    queue.add(vecino);
                }
            }
        }
        System.out.println("\nNo se encontró un camino hacia el destino.");
    }
}
    
