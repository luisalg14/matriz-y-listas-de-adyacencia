/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package grafomatriz;
import java.util.*;




public class GrafoMatriz {
    private final boolean dirigido;
    private final List<String> vertices = new ArrayList<>();
    private final Map<String, Integer> idx = new HashMap<>();
    private int[][] mat = new int[0][0];
    
    public GrafoMatriz(boolean dirigido){
        this.dirigido = dirigido;
    }
    
    public int agregarVertices (String v){
        if (idx.containsKey(v))return idx.get(v);
        int n = vertices.size();
        vertices.add(v);
        idx.put(v, n);
        redimensionar(n + 1);
        return n;
    }
    
    public void agrgarAristas(String u, String v){
        int i = agregarVertices(u);
        int j = agregarVertices(v);
        mat [i][j] = 1;
        if (!dirigido) mat[j][i]=1;
    }
    
    public void imprimirMatriz(){
        int n = vertices.size();
        
        System.out.print("  ");
        for (String v: vertices)System.out.printf("%3s", v);
        System.out.println();
        
        for (int i = 0; i < n; i++){
            System.out.printf("%3s", vertices.get(i));
            for (int j = 0; j < n; j++){
                System.out.printf("%3d", mat[i][j]);
            }
            System.out.println();
        }
    }
    
    private void redimensionar (int n){
        int [][] nueva = new int[n][n];
        for (int i = 0; i <mat.length; i++){
            System.arraycopy(mat[i], 0, nueva [i], 0, mat[i].length);
        }
        mat = nueva;
    }
    
    public static void main (String [] args){
        GrafoMatriz g = new GrafoMatriz(false);
        
        g.agregarVertices("A");
        g.agregarVertices("B");
        g.agregarVertices("C");
        g.agregarVertices("D");
        
        g.agrgarAristas("A", "B");
        g.agrgarAristas("B", "C");
        g.agrgarAristas("C", "D");
        g.agrgarAristas("D", "A");
        
        g.imprimirMatriz();
    }
    
}
