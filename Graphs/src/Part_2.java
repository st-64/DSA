import java.util.*;

public class Part_2 {

    // Edge class used by all algorithms
    public static class Edge {
        int src;
        int dest;

        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    /*
     ------------------- 1.Connected Components: BFS & DFS -------------------
                          0
                         / \
                        1---2
                        |   |
                        3---4
                         \ / \
                          5---6
    */

    public static void createGraphForBfsDfs(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 4));
        graph[3].add(new Edge(3, 5));

        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 3));
        graph[4].add(new Edge(4, 5));

        graph[5].add(new Edge(5, 3));
        graph[5].add(new Edge(5, 4));
        graph[5].add(new Edge(5, 6));

        graph[6].add(new Edge(6, 5));
    }

    public static void bfs(ArrayList<Edge>[] graph) {
        boolean vis[] = new boolean[graph.length];
        Queue<Integer> q = new LinkedList<>();

        // This handles disconnected graphs, though the sample is connected
        for (int i = 0; i < graph.length; i++) {
            if (!vis[i]) {
                q.add(i);
                while (!q.isEmpty()) {
                    int curr = q.remove();
                    if (!vis[curr]) {
                        System.out.print(curr + " ");
                        vis[curr] = true;
                        for (Edge e : graph[curr]) {
                            q.add(e.dest);
                        }
                    }
                }
            }
        }
    }

    public static void dfs(ArrayList<Edge>[] graph) {
        boolean vis[] = new boolean[graph.length];
        for (int i = 0; i < graph.length; i++) {
            if (!vis[i]) {
                dfsUtil(graph, i, vis);
            }
        }
    }

    public static void dfsUtil(ArrayList<Edge>[] graph, int curr, boolean vis[]) {
        System.out.print(curr + " ");
        vis[curr] = true;
        for (Edge e : graph[curr]) {
            if (!vis[e.dest]) {
                dfsUtil(graph, e.dest, vis);
            }
        }
    }

    /*
    ------------------- 2. Cycle Detection (Undirected) -------------------
                         (Cycle)
                        0-------2
                        |\     /
                        | \   /
                        |  \ /
                        |   1
                        |
                        3
                        |
                        4
    */
    public static void createGraphForUndirectedCycle(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));
        graph[0].add(new Edge(0, 3));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 1));

        graph[3].add(new Edge(3, 0));
        graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 3));
    }

    public static boolean detectUndirectedCycle(ArrayList<Edge>[] graph) {
        boolean vis[] = new boolean[graph.length];
        for (int i = 0; i < graph.length; i++) {
            if (!vis[i]) {
                if (detectUndirectedCycleUtil(graph, vis, i, -1)) {
                    return true;
                    //cycle exists in one of the parts
                }
            }
        }
        return false;
    }

    /*
                        0-------2
                        |\     /
                        | \   /
                        |  \ /
                        |   1
                        |
                        3
                        |
                        4
    */

    public static boolean detectUndirectedCycleUtil(ArrayList<Edge>[] graph, boolean vis[], int curr, int par) {
        vis[curr] = true;
        for (Edge e : graph[curr]) {
            //case 3
            if (!vis[e.dest]) {
                if (detectUndirectedCycleUtil(graph, vis, e.dest, curr)) {
                    return true;
                }
            } else if (vis[e.dest] && e.dest != par) { //case 1
                return true;
            }
            //case 2 -> do nothing -> continue
        }
        return false;
    }

    /*
    ------------------- 3. Bipartite Check -------------------
                              0
                             / \
                            1---3
                            |   |
                            2---4
    */
    public static void createGraphForBipartite(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        // Not Bipartite graph (odd-length cycle)
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 3));
    }

    //if graph doesn't have cycle -> Bipartite
    public static boolean isBipartite(ArrayList<Edge>[] graph) {
        int col[] = new int[graph.length];
        Arrays.fill(col, -1);
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < graph.length; i++) {
            if (col[i] == -1) {
                q.add(i);
                col[i] = 0; // 0 for Yellow
                while (!q.isEmpty()) {
                    int curr = q.remove();
                    for (Edge e : graph[curr]) {
                        if (col[e.dest] == -1) {
                            int nextCol = col[curr] == 0 ? 1 : 0;
                            col[e.dest] = nextCol;
                            q.add(e.dest);
                        } else if (col[e.dest] == col[curr]) {
                            return false; // Not Bipartite
                        }
                    }
                }
            }
        }
        return true;
    }

    // ------------------- 4. Cycle Detection (Directed) -------------------
    public static void createGraphForDirectedCycle(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0, 2));
        graph[1].add(new Edge(1, 0));
        graph[2].add(new Edge(2, 3));
        graph[3].add(new Edge(3, 0)); // This edge creates the cycle
    }

    public static boolean isDirectedCycle(ArrayList<Edge>[] graph) {
        boolean vis[] = new boolean[graph.length];
        boolean stack[] = new boolean[graph.length];
        for (int i = 0; i < graph.length; i++) {
            if (!vis[i]) {
                if (isDirectedCycleUtil(graph, i, vis, stack)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isDirectedCycleUtil(ArrayList<Edge>[] graph, int curr, boolean vis[], boolean stack[]) {
        vis[curr] = true;
        stack[curr] = true;
        for (Edge e : graph[curr]) {
            if (stack[e.dest]) {
                return true;
            }
            if (!vis[e.dest] && isDirectedCycleUtil(graph, e.dest, vis, stack)) {
                return true;
            }
        }
        stack[curr] = false;
        return false;
    }

    // ------------------- 5. Topological Sort -------------------
    public static void createGraphForTopSort(ArrayList<Edge> graph[]) {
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

    public static void topSort(ArrayList<Edge>[] graph) {
        boolean vis[] = new boolean[graph.length];
        Stack<Integer> s = new Stack<>();
        for (int i = 0; i < graph.length; i++) {
            if (!vis[i]) {
                topSortUtil(graph, i, vis, s);
            }
        }
        while (!s.isEmpty()) {
            System.out.print(s.pop() + " ");
        }
    }

    public static void topSortUtil(ArrayList<Edge>[] graph, int curr, boolean vis[], Stack<Integer> s) {
        vis[curr] = true;
        for (Edge e : graph[curr]) {
            if (!vis[e.dest]) {
                topSortUtil(graph, e.dest, vis, s);
            }
        }
        s.push(curr);
    }

    // ------------------- Main Driver Method -------------------
    public static void main(String[] args) {
        System.out.println("--- BFS and DFS Traversal ---");
        int V_bfsDfs = 7;
        ArrayList<Edge> graphBfsDfs[] = new ArrayList[V_bfsDfs];
        createGraphForBfsDfs(graphBfsDfs);
        System.out.print("BFS: ");
        bfs(graphBfsDfs);
        System.out.print("\nDFS: ");
        dfs(graphBfsDfs);
        System.out.println("\n");

        System.out.println("--- Undirected Cycle Detection ---");
        int V_undirected = 5;
        ArrayList<Edge> graphUndirected[] = new ArrayList[V_undirected];
        createGraphForUndirectedCycle(graphUndirected);
        System.out.println("Graph has an undirected cycle: " + detectUndirectedCycle(graphUndirected));
        System.out.println();

        System.out.println("--- Bipartite Graph Check ---");
        int V_bipartite = 5;
        ArrayList<Edge> graphBipartite[] = new ArrayList[V_bipartite];
        createGraphForBipartite(graphBipartite);
        System.out.println("Is the graph bipartite: " + isBipartite(graphBipartite));
        System.out.println();

        System.out.println("--- Directed Cycle Detection ---");
        int V_directed = 4;
        ArrayList<Edge> graphDirected[] = new ArrayList[V_directed];
        createGraphForDirectedCycle(graphDirected);
        System.out.println("Graph has a directed cycle: " + isDirectedCycle(graphDirected));
        System.out.println();

        System.out.println("--- Topological Sort ---");
        int V_topSort = 6;
        ArrayList<Edge> graphTopSort[] = new ArrayList[V_topSort];
        createGraphForTopSort(graphTopSort);
        System.out.print("Topological Sort Order: ");
        topSort(graphTopSort);
        System.out.println();
    }
}