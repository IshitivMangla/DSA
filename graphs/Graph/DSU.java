// Disjoint Set Union (Union-Find) Implementation with Union by Size
import java.util.*;

class DSU {
    private int[] parent;
    private int[] rank;
    private int[] size;

    // Constructor
    public DSU(int n) {
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i; // Each node is its own parent
            size[i] = 1;   // Each component initially has size 1
            rank[i] = 0;
        }
    }

    // Find operation with path compression
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Path compression
        }
        return parent[x];
    }

    // Union operation by size
    public boolean unionBySize(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        // If they already belong to the same set, adding this edge forms a cycle
        if (rootX == rootY)
            return false;

        // Attach smaller tree under the larger tree
        if (size[rootX] < size[rootY]) {
            parent[rootX] = rootY;
            size[rootY] += size[rootX];
        } else {
            parent[rootY] = rootX;
            size[rootX] += size[rootY];
        }

        return true;
    }
     public boolean unionByRank(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        // If both nodes have the same root, they are already connected
        if (rootX == rootY)
            return false;

        // Attach smaller tree under the root of the larger tree
        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++; // Increase rank when both have the same rank
        }

        return true;
    }

    // Utility: print parent and size arrays
    public void printStatus() {
        System.out.println("Parent: " + Arrays.toString(parent));
        System.out.println("Size:   " + Arrays.toString(size));
    }
// }

// public class Main {
    // Check if a graph contains a cycle using DSU
    public static boolean hasCycle(int n, int[][] edges) {
        DSU dsu = new DSU(n);

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            // If union returns false, cycle detected
            if (!dsu.unionBySize(u, v)) {
                System.out.println("Cycle detected on edge: (" + u + ", " + v + ")");
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        // Example 1: Graph with a cycle
        int n1 = 4;
        int[][] edges1 = {
            {0, 1},
            {1, 2},
            {2, 3},
            {3, 0}  // This creates a cycle
        };

        System.out.println("Example 1: Graph with a cycle");
        boolean cycle1 = hasCycle(n1, edges1);
        System.out.println("Cycle exists? " + cycle1);
        System.out.println();

        // Example 2: Graph without a cycle
        int n2 = 5;
        int[][] edges2 = {
            {0, 1},
            {1, 2},
            {3, 4}
        };

        System.out.println("Example 2: Graph without a cycle");
        boolean cycle2 = hasCycle(n2, edges2);
        System.out.println("Cycle exists? " + cycle2);
        System.out.println();

        // Example 3: Show DSU internal state
        System.out.println("Example 3: DSU internal state demo");
        DSU dsuDemo = new DSU(6);
        dsuDemo.unionBySize(0, 1);
        dsuDemo.unionBySize(2, 3);
        dsuDemo.unionBySize(1, 2);
        dsuDemo.printStatus();
    }
}
