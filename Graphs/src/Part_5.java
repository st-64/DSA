import java.util.*;

public class Part_5 {

    /**
     * Represents a flight route (an edge in the graph).
     */
    public static class Edge {
        int src;  // Source city
        int dest; // Destination city
        int wt;   // Weight (cost) of the flight

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    /**
     * Helper function to build the adjacency list graph from the flights array.
     */
    public static void createGraph(int [][] flights, ArrayList<Edge> [] graph) {
        // Initialize empty ArrayLists for each city
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        // Add each flight as a directed edge in the graph
        for (int[] flight : flights) {
            int src = flight[0];
            int dest = flight[1];
            int wt = flight[2];
            Edge e = new Edge(src, dest, wt);
            graph[src].add(e);
        }
    }

    /**
     * Stores information for the BFS queue:
     * v:     The current city (vertex)
     * cost:  The total cost to reach this city from the source
     * stops: The number of stops taken to reach this city
     */
    static class Info {
        int v;
        int cost;
        int stops;

        public Info(int v, int c, int s) {
            this.v = v;
            this.cost = c;
            this.stops = s;
        }
    }

    /**
     * Finds the cheapest flight from src to dest with at most k stops.
     *
     * @param n       Number of cities
     * @param flights Flight data as [from, to, price]
     * @param src     Source city
     * @param dest    Destination city
     * @param k       Maximum number of stops allowed
     * @return The cost of the cheapest flight, or -1 if no such route exists.
     */
    public static int cheapestFlight(int n, int [][] flights, int src, int dest, int k) {
        // 1. Create the graph
        ArrayList<Edge> [] graph = new ArrayList[n];
        createGraph(flights, graph);

        // 2. Initialize distance array
        // dist[i] will store the minimum cost to reach city 'i' from 'src'
        int [] dist = new int[n];
        for (int i = 0; i < n; i++) {
            if (i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }

        // 3. Perform BFS using a Queue
        Queue<Info> q = new LinkedList<>();
        q.add(new Info(src, 0, 0)); // Start at source with cost 0 and 0 stops

        while (!q.isEmpty()) {
            Info curr = q.remove();

            // If current path already has more stops than k,
            // we stop exploring this path.
            if (curr.stops > k) {
                break;
            }

            // Explore all neighbors (outgoing flights)
            for (int i = 0; i < graph[curr.v].size(); i++) {
                Edge e = graph[curr.v].get(i);
                int u = e.src;   // current city
                int v = e.dest;  // next city
                int wt = e.wt; // cost of this flight

                // Relaxation step (Bellman-Ford / Dijkstra)
                // If the cost to reach 'u' (curr.cost) + flight cost (wt)
                // is less than the known cost to reach 'v', update it.
                // We only do this if the stops are within the limit (curr.stops <= k).
                // Note: The check curr.stops <= k is slightly redundant
                // because of the `break` above, but it's harmless.
                if (curr.cost + wt < dist[v] && curr.stops <= k) {
                    dist[v] = curr.cost + wt;
                    q.add(new Info(v, dist[v], curr.stops + 1));
                }
            }
        }

        // 4. Return the result
        if (dist[dest] == Integer.MAX_VALUE) {
            // No route found within k stops
            return -1;
        } else {
            // Return the minimum cost to reach the destination within k stops
            return dist[dest];
        }
    }

    public class ConnectingCities {

        /**
         * Represents an edge in the graph.
         * It stores the destination city and the cost (weight) of the edge.
         * Implements Comparable to be used in a PriorityQueue.
         */
        static class Edge implements Comparable<Edge> {
            int dest;
            int cost;

            public Edge(int d, int c) {
                this.dest = d;
                this.cost = c;
            }

            /**
             * Compares two edges based on their cost.
             * This is used by the PriorityQueue to sort edges in ascending order of cost.
             */
            @Override
            public int compareTo(Edge e2) {
                return this.cost - e2.cost; // for ascending order
            }
        }

        /**
         * Finds the minimum cost to connect all cities using Prim's algorithm.
         *
         * @param cities An adjacency matrix representing the cost to travel between cities.
         * cities[i][j] = cost from city i to city j.
         * @return The total minimum cost.
         */
        public static int connectCities(int cities[][]) {
            // PriorityQueue to store edges, ordered by cost (smallest cost first)
            PriorityQueue<Edge> pq = new PriorityQueue<>();

            // Array to keep track of visited cities
            boolean vis[] = new boolean[cities.length];

            // Start Prim's algorithm from city 0
            pq.add(new Edge(0, 0)); // (destination, cost)
            int finalCost = 0;

            while (!pq.isEmpty()) {
                Edge curr = pq.remove(); // Get the edge with the minimum cost

                // If the destination city hasn't been visited yet...
                if (!vis[curr.dest]) {
                    vis[curr.dest] = true; // ...mark it as visited
                    finalCost += curr.cost; // ...add the edge's cost to the total MST cost

                    // Explore all neighbors (all other cities connected to the current one)
                    for (int i = 0; i < cities[curr.dest].length; i++) {
                        // If there is a connection (cost != 0)
                        if (cities[curr.dest][i] != 0) {
                            // Add the new edge to the priority queue
                            pq.add(new Edge(i, cities[curr.dest][i]));
                        }
                    }
                }
            }

            return finalCost;
        }
    }

    //Disjoint Set DS
    public class DisjointSetDS {
        static int n = 7;
        static int par[] = new int[n];
        static int rank[] = new int[n];

        public static void init() {
            for(int i=0; i<n; i++) {
                par[i] = i;
            }
        }

        //O(1)
        //Mathematically union find DS take O(4k) ts complexity but we can say O(1)
        public static int find(int x) {
            if(x == par[x]) {
                return x;
            }

            return par[x] = find(par[x]); //path compression optimization in union find DS
        }

        //O(1)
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

        public static void disJointSetHelper() {
            init();
            System.out.println(find(3));
            union(1, 3);
            System.out.println(find(3));
            union(2, 4);
            union(3, 6);
            union(1, 4);
            System.out.println(find(3));
            System.out.println(find(4));
            union(1, 5);
        }
    }

    /*
        Kruskal's Algo
             -MST Set
                      0
                 10 / | \ 15
                   /  |  \
                  1   |30 2
                   \  |   /
                 40 \ |  / 50
                      3
    */
    public class KruskalsAlgo {
        static class Edge implements Comparable<Edge> {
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

        static void createGraph(ArrayList<Edge> edges) {
            //edges
            edges.add(new Edge(0, 1, 10));
            edges.add(new Edge(0, 2, 15));
            edges.add(new Edge(0, 3, 30));
            edges.add(new Edge(1, 3, 40));
            edges.add(new Edge(2, 3, 50));
        }

        static int n = 4; //vertices
        static int par[] = new int[n];
        static int rank[] = new int[n];

        public static void init() {
            for(int i=0; i<n; i++) {
                par[i] = i;
            }
        }

        //O(1)
        public static int find(int x) {
            if(par[x] == x) {
                return x;
            }
            return par[x] = find(par[x]);
        }

        //O(1)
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

        public static void kruskalsMST(ArrayList<Edge> edges, int V) {
            init();
            Collections.sort(edges); //O(ElogE)
            int mstCost = 0;
            int count = 0;

            for(int i=0; count<V-1; i++) { //O(V)
                Edge e = edges.get(i);
                //(src, dest, wt)

                int parA = find(e.src); //src = a
                int parB = find(e.dest); //dest = b
                if(parA != parB) {
                    union(e.src, e.dest);
                    mstCost += e.wt;
                    count++;
                }
            }

            System.out.println(mstCost);
        }

        public static void kruskalasAlgoHelper() {
            int V = 4;
            ArrayList<Edge> edges = new ArrayList<>();
            createGraph(edges);
            kruskalsMST(edges, V);
        }
    }


    public static class FloodFillAlgo { // 733

        //O(m+n)
        public void helper(int[][] image, int sr, int sc, int color, boolean vis[][], int orgCol) {
            if(sr < 0 || sc < 0 || sr >= image.length || sc >= image[0].length
                    || vis[sr][sc] || image[sr][sc] != orgCol) {
                return;
            }

            vis[sr][sc] = true;
            image[sr][sc] = color;

            //left
            helper(image, sr, sc-1, color, vis, orgCol);
            //right
            helper(image, sr, sc+1, color, vis, orgCol);
            //up
            helper(image, sr-1, sc, color, vis, orgCol);
            //down
            helper(image, sr+1, sc, color, vis, orgCol);
        }

        public int[][] floodFill(int[][] image, int sr, int sc, int color) {
            boolean vis[][] = new boolean[image.length][image[0].length];
            helper(image, sr, sc, color, vis, image[sr][sc]);
            return image;
        }

        public static void floodFillAlgoHelper() {
            // 1. Create an instance of the Classroom to call its methods
            FloodFillAlgo solution = new FloodFillAlgo();

            // 2. Define the sample image from the problem
            int[][] image = {
                    {1, 1, 1},
                    {1, 1, 0},
                    {1, 0, 1}
            };

            // 3. Define the parameters
            int sr = 1;     // start row
            int sc = 1;     // start column
            int newColor = 2; // new color

            // 4. Call the floodFill method
            int[][] result = solution.floodFill(image, sr, sc, newColor);

            // 5. Print the modified image to see the result
            System.out.println("Modified Image:");
            for (int[] row : result) {
                // Use Arrays.toString() for a clean print [2, 2, 2]
                System.out.println(Arrays.toString(row));
            }
        }
    }

    public static void main(String [] args) {
        int n = 4;
        int [][] flights = {{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}};
        int src = 0;
        int dst = 3;
        int k = 1;

        // Call the function and print the result
        // This line is implied by the terminal output "700"
        System.out.println(cheapestFlight(n, flights, src, dst, k));
        System.out.println();

        // Adjacency matrix from the problem description
        int cities[][] = {
                {0, 1, 2, 3, 4},
                {1, 0, 5, 0, 7},
                {2, 5, 0, 6, 0},
                {3, 0, 6, 0, 0},
                {4, 7, 0, 0, 0}
        };

        // Calculate and print the minimum cost
        System.out.println(ConnectingCities.connectCities(cities)); // Output: 10
        System.out.println();

        //Disjoint Set DS
        DisjointSetDS.disJointSetHelper();
        System.out.println();


        //Kruskal's Algorithms (MST)
        KruskalsAlgo.kruskalasAlgoHelper();
        System.out.println();

        //Flood Fill Algo (Implicit Graph)
        FloodFillAlgo.floodFillAlgoHelper();

    }
}
