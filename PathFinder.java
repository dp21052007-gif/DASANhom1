import java.util.Arrays;

public class PathFinder {
    public static void runDijkstra(Graph g, int s, int t, double[] dist, int[] prev){
        Arrays.fill(dist, Double.POSITIVE_INFINITY);
        Arrays.fill(prev, -1);

        dist[s] = 0;

        MinHeap heap = new MinHeap();
        heap.insert(s, 0);

        while(!heap.isEmpty()){
            double d = heap.minkey();
            int u = heap.extractMin();

            if(d > dist[u]) continue;
            if(u == t) break;

            for(Graph.Edge e = g.head(u); e != null; e = e.next){
                double qd = d + e.weight;
                if(qd < dist[e.to]){
                    dist[e.to] = qd;
                    prev[e.to] = u;
                    heap.insert(e.to, qd);
                }
            }
        }
    }

    public static void printPath(double[] dist, int[] prev, int t){
        if(dist[t] == Double.POSITIVE_INFINITY){
            System.out.print("Khong tim thay duong!");
            return;
        }

        String path = String.valueOf(t);
        for(int v = prev[t]; v != -1; v = prev[v]){
            path = v + "->" + path;
        }
        System.out.println("Lo trinh: " + path);
        System.out.println("Do dai: " + dist[t] + "km");
    }

    public static void Dijkstra(Graph g, int s, int t){
        double[] dist = new double[g.size()];
        int[] prev = new int[g.size()];
        
        runDijkstra(g , s, t, dist, prev);
        printPath(dist, prev, t);
    }

   /* test Dijsktra
   public static void main(String[] args){
        Graph g = new Graph(4);
        g.addRoad(0, 1, 4);
        g.addRoad(0, 2, 1);
        g.addRoad(2, 1, 2);
        g.addRoad(1, 3, 5);

        Dijkstra(g, 0, 3);
    } */ 
}
