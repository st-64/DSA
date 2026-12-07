import java.util.*;

public class KruskalAlgo {
    public static class Edge implements Comparable<Edge> {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }

        @Override
        public int compareTo(Edge e2) {
            return this.wt - e2.wt;
        }
    }

    // UPDATED INPUT GRAPH (Designed to force a cycle)
    static void createGraph(ArrayList<Edge> edges) {
        // 1. Lightest (Will be picked 1st)
        edges.add(new Edge(0, 1, 10));

        // 2. Second Lightest (Will be picked 2nd)
        edges.add(new Edge(1, 2, 15));

        // 3. Third Lightest -> THIS CAUSES THE CYCLE (Will be skipped)
        // Because 0 and 2 are already connected via node 1
        edges.add(new Edge(0, 2, 20));

        // 4. Heaviest (Will be picked 3rd)
        edges.add(new Edge(2, 3, 40));
    }

    static int n = 4; // vertices
    static int [] par = new int[n];
    static int [] rank = new int[n];

    public static void init() {
        for(int i=0; i<n; i++) {
            par[i] = i;
            rank[i] = 0;
        }
    }

    public static int find(int x) {
        if(par[x] == x) {
            return x;
        }
        return par[x] = find(par[x]);
    }

    public static void union(int a, int b) {
        int parA = find(a);
        int parB = find(b);

        if(rank[parA] == rank[parB]) {
            par[parB] = parA;
            rank[parA]++;
        } else if(rank[parA] < rank[parB]) {
            par[parA] = parB;
        } else {
            par[parB] = parA;
        }
    }

    public static void KruskalMST(ArrayList<Edge> edges, int V) {
        ArrayList<Edge> arr =  new ArrayList<>();
        init();
        Collections.sort(edges);
        int mstCost = 0;
        int count = 0;

        // Using i < edges.size() as a safety check in case graph is disconnected
        for(int i=0; count < V-1 && i < edges.size(); i++) {
            Edge e = edges.get(i);

            int parA = find(e.src);
            int parB = find(e.dest);

            // VISUALIZING THE LOGIC
            System.out.print("Checking edge (" + e.src + "," + e.dest + ") wt:" + e.wt + " ... ");

            if(parA != parB) {
                arr.add(new Edge(e.src, e.dest, e.wt));
                union(e.src, e.dest);
                mstCost += e.wt;
                count++;
                System.out.println("ADDED (Count is now " + count + ")");
            } else {
                // This block runs when a cycle is detected
                System.out.println("CYCLE DETECTED (Skipping edge)");
            }
        }

        System.out.println();
        for(Edge e: arr) {
            System.out.println("src = " + e.src + ", dest = " + e.dest + ", wt = " + e.wt);
        }

        System.out.println("\nTotal MST Cost: " + mstCost);

    }

    public static void main(String [] args) {
        int V = 4;
        ArrayList<Edge> edges = new ArrayList<>();
        createGraph(edges);
        KruskalMST(edges, V);
    }
}