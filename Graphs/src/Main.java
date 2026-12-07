/*
Graph
    -Networks of nodes
        1 -- 6 --- 4 --- 9
                   |
                   |
                   3
                  / \
                 12  8


                 1 (vertex/vertices)
                 | (edge)
                 6
                 |
                 4
                / \
               3   9
              / \
             12  8

             both are same. It's make by me not AC.

    Edges:
        - two types:
        (1) Uni-Directional (Directed graph)
            A ----> B
        (2) Un-Directed (Undirected graph)
            A ----- B
        (2) Bi-Directional
            A <---> B

    Types:
        -two types:
            -Weighted Graph
                  (1)   (5)   (-1)
                1 --- 6 --- 4 --- 9
                            | (3)
                            3

            -UnWeighted Graph
                1 --- 6 --- 4 --- 9
                            |
                            3

    Storing a Graph - structure/represent
        -Adjacency List
        -Adjacency Matrix

        -Edge List
        -2D Matrix (Implicit Graph)

    Applications of Graphs
        a. Maps (Shorted Path)
        b. Social Networks
        c. Delivery Networks (Shortest Cyclic Route)
        d. Physics & Chemistry
        e. Routing Algorithms
        f. Machine Learning (Computation Graphs)
        g. Dependency Graph
        h. Computer Vision
        i. Graph Databases
        j. Research

*/


import java.util.*;

public class Main {
    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge (int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }

    //BFS
//    static void createGraph(ArrayList<Edge> [] graph) {
//        for (int i = 0; i < graph.length; i++) {
//            graph[i] = new ArrayList<>();
//        }
//
//        graph[0].add(new Edge(0, 1, 1));
//        graph[0].add(new Edge(0, 2, 1));
//
//        graph[1].add(new Edge(1, 0, 1));
//        graph[1].add(new Edge(1, 3, 1));
//
//        graph[2].add(new Edge(2, 0, 1));
//        graph[2].add(new Edge(2, 4, 1));
//
//        graph[3].add(new Edge(3, 1, 1));
//        graph[3].add(new Edge(3, 4, 1));
//        graph[3].add(new Edge(3, 5, 1));
//
//        graph[4].add(new Edge(4, 2, 1));
//        graph[4].add(new Edge(4, 3, 1));
//        graph[4].add(new Edge(4, 5, 1));
//
//        graph[5].add(new Edge(5, 3, 1));
//        graph[5].add(new Edge(5, 4, 1));
//        graph[5].add(new Edge(5, 6, 1));
//
//        graph[6].add(new Edge(6, 5, 1));
//    }

    public static void bfs(ArrayList<Edge> [] graph) {
        Queue<Integer> queue = new LinkedList<>();
        boolean [] vis = new boolean[graph.length];
        queue.add(0); //source = 0

        while (!queue.isEmpty()) { 
            int curr = queue.remove();

            if (!vis[curr]) { //visit curr
                System.out.print(curr + " ");
                vis[curr] = true;
                for (int i = 0; i < graph[curr].size(); i++) {
                    Edge e = graph[curr].get(i);
                    queue.add(e.dest);
                }
            }
        }

    }


    //DFS
    static void createGraph(ArrayList<Edge> [] graph) {
        for (int i = 0; i < graph.length ; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));

        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));

        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));

        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));

        graph[5].add(new Edge(5, 3, 1));
        graph[5].add(new Edge(5, 4, 1));
        graph[5].add(new Edge(5, 6, 1));

        graph[6].add(new Edge(6, 5, 1));
    }

    public static void dfs(ArrayList<Edge> [] graph, int curr, boolean [] vis) { //O(V+E)
        //visit
        System.out.print(curr + " ");
        vis[curr] = true;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);

            if (!vis[e.dest])
                dfs(graph, e.dest, vis);
        }
    }

    /*
        Has Path?
            -For given src & dest, tell if a path exists from
            src to dest.
            src =0, dest = 5
    */
    public static boolean hasPath(ArrayList<Edge> [] graph, int src, int dest, boolean [] vis, ArrayList<Integer> arr) { //O(V+E)
        if (src == dest)
            return true;

        vis[src] = true;
        for(int i = 0; i < graph[src].size(); i++) {
            Edge e = graph[src].get(i);
            //e.dest = neighbours
            if(!vis[e.dest] && hasPath(graph, e.dest, dest, vis, arr)) {
                arr.add(e.dest);
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        /*
        Create a Graph
            -Adjacency List
                        (5)
                    0 ------ 1
                            / \
                       (1) /   \ (3)
                          /     \
                          2 ---- 3
                          |  (1)
                      (2) |
                          |
                          4
        */

//        int v = 5;
//        ArrayList<Edge> [] graph = new ArrayList[v];// null -> empty AL
//
//        for (int i = 0; i < v; i++)
//            graph[i] = new ArrayList<>();
//
//        //0 -vertex
//        graph[0].add(new Edge(0, 1, 5));
//
//        //1 -vertex
//        graph[1].add(new Edge(1, 0, 5));
//        graph[1].add(new Edge(1, 2, 1));
//        graph[1].add(new Edge(1, 3, 3));
//
//        //2 -vertex
//        graph[2].add(new Edge(2, 1, 1));
//        graph[2].add(new Edge(2, 3, 1));
//        graph[2].add(new Edge(2, 4, 4));
//
//        //3 -vertex
//        graph[3].add(new Edge(3, 1, 3));
//        graph[3].add(new Edge(3, 2, 1));
//
//        //4
//        graph[4].add(new Edge(4, 2, 2));
//
//
//        //2's neighbours
//        for (int i = 0; i < graph[2].size(); i++) {
//            Edge e = graph[2].get(i); //src, dest, wt
//            System.out.println(e.dest);
//        }

        /*
        Graph Traversals
            -Breadth First Search(BFS)
            -Depth First Search(DFS)
        */

        /*
        Breadth First Search(BFS)
            -Go to immediate neighbors first
                1 --- 3
               /      | \
              0       |  5 -- 6
              \       |
               2 ---- 4
        */

//        int v = 7;
//        ArrayList<Edge> [] graph = new ArrayList[v];
//        createGraph(graph);
//        bfs(graph);

        /*
        Depth First Search(DFS)
            -Keep going to the first neighbor
                1 --- 3
               /      | \
              0       |  5 -- 6
              \       |
               2 ---- 4
        */
//
//        int v = 7;
//        ArrayList<Edge> [] graph = new ArrayList[v];
//        createGraph(graph);
//        dfs(graph, 0, new boolean[v]);


        /*
        Has Path?
            -For given src & dest, tell if a path exists from
            src to dest.
            src =0, dest = 5
        */

        int V = 7;
        ArrayList<Edge> [] graph = new ArrayList[V];
        createGraph(graph);
        ArrayList<Integer> arr = new ArrayList<>();
        System.out.println(hasPath(graph, 0, 5, new boolean[V], arr));
        arr.addLast(0);
        for (int i = arr.size()-1; i >= 0; i--) {
            System.out.print(arr.get(i) + " ");
        }

        System.out.println("Done");

    }
}