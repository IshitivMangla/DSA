import java.util.*;

public class GraphTraversal {

    ArrayList<ArrayList<Integer>> adjList;
    
    GraphTraversal(int nodes){
        adjList = new ArrayList<>();
        for(int i=0;i<nodes;i++){
            adjList.add(new ArrayList<>());
        }
    }
    
    public void addEdgesInList(int edges[][], boolean isDirected){
        for(int edge[] : edges){
            int u = edge[0];
            int v = edge[1];
            //directed
            if(isDirected){
                adjList.get(u).add(v);
            }else{
                //undirected
                adjList.get(u).add(v);
                adjList.get(v).add(u);
            }
        }
    }
    public void printList(){
        for(int i=0;i<adjList.size();i++){
            System.out.print(i + " -> ");
            System.out.print("[");
            for(int j=0;j<adjList.get(i).size();j++){
                System.out.print(adjList.get(i).get(j));
                if(j!=adjList.get(i).size()-1){
                    System.out.print(", ");
                }
            }
            System.out.print("]");
            System.out.println();
        }
    }

    public ArrayList<Integer> graphdfs(int V, ArrayList<ArrayList<Integer>> adj){
        ArrayList<Integer> result = new ArrayList<>();
        boolean visited[] = new boolean[V];

        for (int i = 0; i < visited.length; i++) {
            if(!(visited[i])){
                dfs(i, adj, result, visited);
            }
        }
        return result;
    }

    public void dfs(int node, ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> res, boolean[] visited){
        visited[node] = true;
        res.add(node);
        for (int neighbour : adj.get(node)) {
            if (!(visited[neighbour])) {
                dfs(node, adj, res, visited);
            }
        }
    }

    public ArrayList<Integer> graphbfs(int V, ArrayList<ArrayList<Integer>> adj){
        ArrayList<Integer> result = new ArrayList<>();
        boolean visited[] = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        visited[0] = true;
        q.offer(0);
        while (!q.isEmpty()) {
            int node = q.poll();
            result.add(node);
            for (int neighbour : adj.get(node)) {
                visited[neighbour] = true;
                q.offer(neighbour);
            }
        }
        return result;
    }

    public static void main(String[] args) {

        int nodes = 4;
        int edges[][] = {{0,2},{0,1},{1,3}};

        System.out.println("UnDirected Graph->");
        Graph graph = new Graph(nodes);
        graph.addEdgesInList(edges,false);
        graph.printList();
        System.out.println("Directed Graph->");
        Graph graph2 = new Graph(nodes);
        graph2.addEdgesInList(edges,true);
        graph2.printList();

    }
}
