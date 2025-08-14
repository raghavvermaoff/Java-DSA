import java.util.*;

public class bellmanfordOptimize {
    static class Edge{
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }   
    }
    //Edge[]
    static void createGraph(ArrayList<Edge> graph){ // True - cycle exists
        graph.add(new Edge(0, 1,2));
        graph.add(new Edge(0, 2,4));
        graph.add(new Edge(1, 2, -4));
        graph.add(new Edge(2, 3, 2));
        graph.add(new Edge(3, 4, 4));
        graph.add(new Edge(4, 1, -1));

    }

    public static void bellmanFord(ArrayList<Edge> graph, int src, int V){
        int dist[] = new int[V];
        for (int i = 0; i < dist.length; i++) {
            if (i != src) {
                dist[i] = Integer.MAX_VALUE;//+infinity
            }
        }

        //total time complex - O(V*E)
        for (int i = 0; i < V-1; i++) {
            //edges - O(E)
            for (int j = 0; j < graph.size(); j++) {
                    Edge e = graph.get(j);
                    //u,v,w
                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;
                    //relaxation
                    if (dist[u] != Integer.MAX_VALUE && dist[u]+wt < dist[v]) {//update distance of src to v
                        dist[v] = dist[u] + wt;
                    }
                }
            }
        //print
        for (int i = 0; i < dist.length; i++) {
            System.out.print(dist[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int V = 5;
        // ArrayList<Edge> graph [] = new ArrayList[V];
        ArrayList<Edge> graph = new ArrayList<>();
        createGraph(graph);

        int src = 0;
        bellmanFord(graph, 0, V);

    }
}
