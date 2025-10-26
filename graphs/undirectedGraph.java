public class undirectedGraph {


    private int V; // number of vertices
    private int E; // number of edges
    private int[][] adjMatrix;

    public undirectedGraph(int nodes){
        this.V = nodes;
        this.E = 0;
        this.adjMatrix = new int[nodes][nodes];
    }
    public void addEdge(int u, int v){
        this.adjMatrix[u][v] = 1;
        this.adjMatrix[v][u] = 1;
        E++;
    }
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append(V + " Vertices, " + E +" Edges \n");
        for(int v = 0; v<V; v++){
            sb.append(v+": ");
            for(int w : adjMatrix[v]){
                sb.append(w+" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        undirectedGraph ug = new undirectedGraph(4);
        ug.addEdge(0,1);
        ug.addEdge(1,2);
        ug.addEdge(2,3);
        ug.addEdge(3,0);
        System.out.println(ug);
    }

}