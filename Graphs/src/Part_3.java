import java.util.*;

public class Part_3 {
    public static class Edge {
        int src;
        int dest;

        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    /*
    Topological Sort using Kahn's Algorithm (which uses Breadth-First Search)
         Vertices :   0  1  2  3  4  5
        -in-degree :  2  2  1  1  0  0
        -out-degree : 0  0  1  1  2  2

                5 -----> 0 <----- 4
                |                 |
                |                 |
                '-> 2 -> 3 -> 1 <-'

        -Fact: A DAG has atleast one vertex with in-degree 0
         and one vertex with out-degree 0.

         -Note : Test Your Understanding!
            LC: 210 Course Schedule II
    */
    static void createGraphForTopSort(ArrayList<Edge> [] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[2].add(new Edge(2, 3));
        graph[3].add(new Edge(3, 1));
        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));
        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));
    }

    public static void calcIndeg(ArrayList<Edge>[] graph, int [] indeg) {
        for (int i = 0; i < graph.length; i++) {
            for (int j = 0; j < graph[i].size(); j++) {
                Edge e = graph[i].get(j);
                indeg[e.dest]++;
            }
        }
    }

    public static void topSort(ArrayList<Edge>[] graph) {
        int [] indeg = new int[graph.length];
        calcIndeg(graph, indeg);
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < indeg.length; i++) {
            if (indeg[i] == 0) {
                q.add(i);
            }
        }

        // bfs
        while (!q.isEmpty()) {
            int curr = q.remove();
            System.out.print(curr + " "); // topological sort print

            for (int i = 0; i < graph[curr].size(); i++) {
                Edge e = graph[curr].get(i);
                indeg[e.dest]--;
                if (indeg[e.dest] == 0) {
                    q.add(e.dest);
                }
            }
        }
        System.out.println();
    }

    /*
    All Paths From Source To Target
            5 -----> 0 <----- 4
            |        |        |
            |        |        |
            '-> 2 -> 3 -> 1 <-'
    */
    static void createGraphForPrintAllPath(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 3));
        graph[2].add(new Edge(2, 3));
        graph[3].add(new Edge(3, 1));
        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));
        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));
    }

    // Time complexity: O(V^V) - exponential
    static boolean isPathExist = false;
    public static void printAllPath(ArrayList<Edge>[] graph, int src, int dest, String path) {
        if (src == dest) {
            isPathExist = true;
            System.out.println(path + dest);
            return;
        }

        for (int i = 0; i < graph[src].size(); i++) {
            Edge e = graph[src].get(i);
            printAllPath(graph, e.dest, dest, path + src);
        }
    }


    /*
    Dijkstra's Algorithm
        -Shortest Paths from the source to all vertices (weighted graph)
         2         7
    (0)---> (1) -----> (3) ------+
     |       |          ↑        |
     |       | 1        | 2      | 1
     |       |          |        |
     |       ↓          |        ↓
     +----> (2) -----> (4) ----> (5)
        4          3         5
    */

    public static class Dijkstra {
        static class Edge {
            int src;
            int dest;
            int wt;

            public Edge(int s, int d, int w) {
                this.src = s;
                this.dest = d;
                this.wt = w;
            }
        }

        static void createGraph(ArrayList<Edge> [] graph) {
            for (int i = 0; i < graph.length; i++) {
                graph[i] = new ArrayList<>();
            }

            graph[0].add(new Edge(0, 1, 2));
            graph[0].add(new Edge(0, 2, 4));

            graph[1].add(new Edge(1, 3, 7));
            graph[1].add(new Edge(1, 2, 1));

            graph[2].add(new Edge(2, 4, 3));

            graph[3].add(new Edge(3, 5, 1));

            graph[4].add(new Edge(4, 3, 2));
            graph[4].add(new Edge(4, 5, 5));

//            graph[0].add(new Edge(0, 1, 2));
//            graph[0].add(new Edge(0, 2, 4));
//
//            graph[1].add(new Edge(1, 2, -4));
//
//            graph[2].add(new Edge(2, 3, 2));
//
//            graph[3].add(new Edge(3, 4, 4));
//
//            graph[4].add(new Edge(4, 1, -1));
        }

        static class Pair implements Comparable<Pair> {
            int n;
            int path;

            public Pair(int n, int path) {
                this.n = n;
                this.path = path;
            }

            @Override
            public int compareTo(Pair p2) {
                return this.path - p2.path; // path based sorting for my pairs
            }
        }

        //TC: O(V + E log V)
        public static void dijkstra(ArrayList<Edge>[] graph, int src) {
            int dist[] = new int[graph.length]; // dist[i] -> src to i
            for (int i = 0; i < graph.length; i++) {
                if (i != src) {
                    dist[i] = Integer.MAX_VALUE; // +infinity
                }
            }

            boolean [] vis = new boolean[graph.length];
            PriorityQueue<Pair> pq = new PriorityQueue<>();
            pq.add(new Pair(src, 0));

            //loop
            while (!pq.isEmpty()) {
                Pair curr = pq.remove();
                if (!vis[curr.n]) {
                    vis[curr.n] = true;
                    //neighbours
                    for (int i = 0; i < graph[curr.n].size(); i++) {
                        Edge e = graph[curr.n].get(i);
                        int u = e.src;
                        int v = e.dest;
                        int wt = e.wt;

                        if (dist[u] + wt < dist[v]) { // update distance of src to v
                            dist[v] = dist[u] + wt;
                            pq.add(new Pair(v, dist[v]));
                        }
                    }
                }
            }

            //print all source to vertices shortest dist
            for (int i = 0; i < dist.length; i++) {
                System.out.print(dist[i] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String [] args) {
        //Topological Sort using BFS (Kahn's Algorithm)
//        int V = 6;
//        ArrayList<Edge> [] graph = new ArrayList[V];
//        createGraphForTopSort(graph);
//        topSort(graph);


        //All Paths From Source To Target
//        int V = 6;
//        ArrayList<Edge> graph[] = new ArrayList[V];
//        createGraphForPrintAllPath(graph);
//
//        int src = 5, dest = 1;
//        System.out.println("All paths from " + src + " to " + dest + ":");
//        printAllPath(graph, src, dest, "");
//        if (isPathExist)
//            System.out.println("Path Exists");
//        else
//            System.out.println("Path Not Exist");

        //Dijkstra's Algorithm
        int V = 6;
//        int V = 5;
        ArrayList<Dijkstra.Edge> graph[] = new ArrayList[V];
        Dijkstra.createGraph(graph);

        int src = 0;
        Dijkstra.dijkstra(graph, src);
    }
}