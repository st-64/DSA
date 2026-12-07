import java.util.*;
/*
(DP)
Bellman Ford Algorithm
    -Shortest Paths from the source to all vertices (negative edges)
*/
public class Part_4 {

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

    /*
    Impl 1: Adjacency List
        -This implementation uses an array of ArrayList<Edge>
        to represent the graph.The main algorithm iterates
        through all vertices and then all edges for each vertex.
    */
    static void createGraph(ArrayList<Edge> graph[]) {
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));

        graph[1].add(new Edge(1, 2, -4));

        graph[2].add(new Edge(2, 3, 2));

        graph[3].add(new Edge(3, 4, 4));

        graph[4].add(new Edge(4, 1, -1));

//        graph[0].add(new Edge(0, 1, 2));
//        graph[0].add(new Edge(0, 2, 4));
//
//        graph[1].add(new Edge(1, 3, 7));
//        graph[1].add(new Edge(1, 2, 1));
//
//        graph[2].add(new Edge(2, 4, 3));
//
//        graph[3].add(new Edge(3, 5, 1));
//
//        graph[4].add(new Edge(4, 3, 2));
//        graph[4].add(new Edge(4, 5, 5));
    }


    public static void bellmanFord(ArrayList<Edge> graph[], int src) {
        int dist[] = new int[graph.length];
        for(int i=0; i<dist.length; i++) {
            if(i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }

        int V = graph.length;
        //O(V*E)
        //algo - O(V)
        for(int i=0; i<V-1; i++) {
            //edges - O(E)
            for(int j=0; j<graph.length; j++) {
                for(int k=0; k<graph[j].size(); k++) {
                    Edge e = graph[j].get(k);
                    //u, v, wt
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;
                    //relaxation
                    if(dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]) {
                        dist[v] = dist[u] + wt;
                    }
                }
            }
        }

        //print
        for(int i=0; i<dist.length; i++) {
            System.out.print(dist[i]+" ");
        }
        System.out.println();
    }


    // The graph is now a single list of all edges
    static void createGraph(ArrayList<Edge> edgeList) {
        edgeList.add(new Edge(0, 1, 2));
        edgeList.add(new Edge(0, 2, 4));
        edgeList.add(new Edge(1, 2, -4));
        edgeList.add(new Edge(2, 3, 2));
        edgeList.add(new Edge(3, 4, 4));
        edgeList.add(new Edge(4, 1, -1));


//        edgeList.add(new Edge(0, 1, 2));
//        edgeList.add(new Edge(0, 2, 4));
//
//        edgeList.add(new Edge(1, 3, 7));
//        edgeList.add(new Edge(1, 2, 1));
//
//        edgeList.add(new Edge(2, 4, 3));
//
//        edgeList.add(new Edge(3, 5, 1));
//
//        edgeList.add(new Edge(4, 3, 2));
//        edgeList.add(new Edge(4, 5, 5));
    }


    public static void bellmanFord(ArrayList<Edge> edgeList, int V, int src) {
        int dist[] = new int[V];
        for(int i=0; i<dist.length; i++) {
            if(i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }

        //algo
        // Run V-1 times
        for(int i=0; i<V-1; i++) {
            // Iterate over all edges
            for(Edge e : edgeList) {
                int u = e.src;
                int v = e.dest;
                int wt = e.wt;
                //relaxation
                if(dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]) {
                    dist[v] = dist[u] + wt;
                }
            }
        }

        //print
        for(int i=0; i<dist.length; i++) {
            System.out.print(dist[i]+" ");
        }
        System.out.println();
    }



    //Minimum Spanning Tree (MST): Prim's Algo
    static void createGraphForPrimsAlgo(ArrayList<Edge> graph[]) {
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 10));
        graph[0].add(new Edge(0, 2, 15));
        graph[0].add(new Edge(0, 3, 30));

        graph[1].add(new Edge(1, 0, 10));
        graph[1].add(new Edge(1, 3, 40));

        graph[2].add(new Edge(2, 0, 15));
        graph[2].add(new Edge(2, 3, 50));

        graph[3].add(new Edge(3, 0, 30));
        graph[3].add(new Edge(3, 1, 40));
        graph[3].add(new Edge(3, 2, 50));
    }

    static class Pair implements Comparable<Pair> {
        int v;
        int cost;
        int parent;

        public Pair(int v, int c, int parent) {
            this.v = v;
            this.cost = c;
            this.parent = parent;
        }

        @Override
        public int compareTo(Pair p2) {
            return this.cost - p2.cost; //ascending
        }
    }

    //O(ElogE)
    public static void prims(ArrayList<Edge> graph[], ArrayList<Edge> edgeList) {
        boolean vis[] = new boolean[graph.length];
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        pq.add(new Pair(0, 0, -1));
        int finalCost = 0; //MST Cost/total min Weight

        while(!pq.isEmpty()) {
            Pair curr = pq.remove();
            if(!vis[curr.v]) {
                vis[curr.v] = true;
                finalCost += curr.cost;
                if (curr.parent != -1)
                    edgeList.add(new Edge(curr.parent, curr.v, curr.cost));

                for(int i=0; i<graph[curr.v].size(); i++) {
                    Edge e = graph[curr.v].get(i);
                    pq.add(new Pair(e.dest, e.wt, curr.v));
                }
            }
        }
        System.out.println("final(min) cost of MST = " + finalCost);

        // Print edges of MST
        System.out.println("Edges in the MST:");
        for (Edge e : edgeList) {
            System.out.println(e.src + " -- " + e.dest + " (" + e.wt + ")");
        }
    }


    public static void main(String args[]) {
        /*
        Bellman Ford Algorithm
            -Shortest Paths from the source to all vertices (negative edges)
                -Perform this operation V-1 times
                for all edges (u, v)
                if dist[u] + wt(u, v) < dist[v]
                dist[v] = dist[u] + wt(u, v)

                        1 -------> 2
                        ↑          |
                        |          |
                        |          ↓
                        2 -------> 3


        */
//        int V = 5;
//        int V = 6;
//        ArrayList<Edge> graph[] = new ArrayList[V];
//        createGraph(graph);
//        bellmanFord(graph, 0);


//         Create a single list to store all edges
//        ArrayList<Edge> edgeList = new ArrayList<>();
//        createGraph(edgeList);
//        bellmanFord(edgeList, V, 0);


        /*
        Minimum Spanning Tree (MST)
            -A minimum spanning tree (MST) or minimum weight spanning tree
            is a subset of the edges of a connected, edge-weighted undirected
            graph that connects all the vertices together, without any cycles
            and with the minimum possible total edge weight.

            -Prims Algorithm
                -MST Set
                      0
                 10 / | \ 15
                   /  |  \
                  1   |30 2
                   \  |   /
                 40 \ |  / 50
                      3

        */

        int V = 4;
        ArrayList<Edge> graph[] = new ArrayList[V];
        ArrayList<Edge> edgeArrayList = new ArrayList<>();
        createGraphForPrimsAlgo(graph);
        prims(graph, edgeArrayList);


    }
}