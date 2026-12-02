/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package grafos;

import java.util.ArrayList;

/**
 *
 * @author camil
 */

public class Grafos {
 
    public static void main(String[] args) { 
        String texto = cargaArchivo("C:\\Users\\camil\\Documents\\FundamentosdeComputacion3\\FundamentosdeComputacion3\\fd_3\\fundamentos_3_2026\\grafos\\src\\grafo_salon3.txt");
        System.out.println("Contenido del archivo:\n" + texto);
        grafosArrays grafo = new grafosArrays(texto);
        grafo.display();
        grafo.DFS("Angel", "Luna");
        grafo.BFS("Luna", "Angel");
        String caminoDijkstra = grafo.caminoMasCorto("Angel", "Luna");
        System.out.println(caminoDijkstra);
        System.out.println("\nGrafoListas");
        GrafoLista grafoListas = new GrafoLista(texto);
        grafoListas.display();
        grafoListas.DFS("Angel", "Luna");
        grafoListas.BFS("Angel", "Luna");
        String caminoLista = grafoListas.caminoMasCorto("Angel", "Luna");
        System.out.println(caminoLista);
        //hacer bfs y camino mas corto ;; Captura de pantalla, tres grafos 
    }
      public static String cargaArchivo(String ruta) {
        String contenido = "";
        try {
            java.io.File archivo = new java.io.File(ruta);
            java.util.Scanner scanner = new java.util.Scanner(archivo);
            while(scanner.hasNextLine()) {
                contenido += scanner.nextLine() + "\n";
            }
            scanner.close();
        } catch (java.io.FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + ruta);
        }
        return contenido;
    }
}  

      
      

