import java.util.*;

class Pair {
    int node;
    int weight;

    Pair(int node, int weight) {
        this.node = node;
        this.weight = weight;
    }

    public String toString() {
        return "(" + node + "," + weight + ")";
    }
}

public class Dijkastras {
    ArrayList<ArrayList<Pair>> adjListWithWeight = new ArrayList<>();

    public Dijkastras(int nodes) {
        for (int i = 0; i < nodes; i++) {
            adjListWithWeight.add(new ArrayList<>());
        }
    }

    public void addEdge(int u, int v, int w) {
        adjListWithWeight.get(u).add(new Pair(v, w));
        // If undirected graph:
        // adjListWithWeight.get(v).add(new Pair(u, w));
    }

    
    public void printWeightedList() {
        for (int i = 0; i < adjListWithWeight.size(); i++) {
            System.out.print(i + " -> ");
            System.out.print("[");
            for (int j = 0; j < adjListWithWeight.get(i).size(); j++) {
                System.out.print(adjListWithWeight.get(i).get(j));
                if (j != adjListWithWeight.get(i).size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.print("]");
            System.out.println();
        }
    }

    public int[] dijkstra(int startNode, int numberOfNodes) {
        int[] dist = new int[numberOfNodes];
        boolean[] visited = new boolean[numberOfNodes];  // new visited array

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[startNode] = 0;

        PriorityQueue<Pair> pq = new PriorityQueue<>(Comparator.comparingInt(p -> p.weight));
        pq.add(new Pair(startNode, 0));

        while (!pq.isEmpty()) {
            Pair current = pq.poll();
            int currentNode = current.node;
            int currentDist = current.weight;

            // Skip if already visited
            if (visited[currentNode]) continue;

            // Mark node as visited
            visited[currentNode] = true;

            for (Pair neighbor : adjListWithWeight.get(currentNode)) {
                int nextNode = neighbor.node;
                int edgeWeight = neighbor.weight;

                if (!visited[nextNode] && dist[nextNode] > currentDist + edgeWeight) {
                    dist[nextNode] = currentDist + edgeWeight;
                    pq.add(new Pair(nextNode, dist[nextNode]));
                }
            }
        }

        return dist;
    }


    public static void main(String[] args) {
        Dijkastras g = new Dijkastras(5);
        g.addEdge(0, 1, 10);
        g.addEdge(0, 2, 3);
        g.addEdge(1, 2, 1);
        g.addEdge(2, 1, 4);
        g.addEdge(2, 3, 2);
        g.addEdge(3, 4, 7);
        g.addEdge(4, 3, 9);

        g.printWeightedList();

        int[] distances = g.dijkstra(0, 5);
        System.out.println("Shortest distances from node 0:");
        for (int i = 0; i < distances.length; i++) {
            System.out.println("Node " + i + ": " + distances[i]);
        }
    }
}
