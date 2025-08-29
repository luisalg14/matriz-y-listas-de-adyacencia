/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package grafolista;
import java.util.*;


public class GrafoLista {
    private Map<String, List<String>> grafo = new HashMap<>();
    private boolean dirigido;
    
    public GrafoLista(boolean dirigido){
        this.dirigido = dirigido;
    }
    
    public void agregarVertice(String v){
        grafo.putIfAbsent(v, new ArrayList<>()); 
    }
    
    public void agregarArista(String u, String v){
        agregarVertice(u);
        agregarVertice(v);
        grafo.get(u).add(v);
        if (!dirigido){
            grafo.get(v).add(u);
        }
    }
    
    public void mostrarGrafo(){
        for (String v : grafo.keySet()){
            System.out.println(v + "->" + grafo.get(v));
        }
    }

    public static void main(String[] args) {
       GrafoLista g = new GrafoLista(false);
       
       g.agregarArista("A", "B");
       g.agregarArista("A", "C");
       g.agregarArista("B", "D");
       
       g.mostrarGrafo();
       
    }
    
}
