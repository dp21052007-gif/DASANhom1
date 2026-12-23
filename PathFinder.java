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

            for(Graph.Node e = g.neighbors(u); e != null; e = e.next){
                double qd = d + e.w;
                if(qd < dist[e.v]){
                    dist[e.v] = qd;
                    prev[e.v] = u;
                    heap.insert(e.v, qd);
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
        double[] dist = new double[g.nodeCount()];
        int[] prev = new int[g.nodeCount()];
        
        runDijkstra(g , s, t, dist, prev);
        printPath(dist, prev, t);
    }
    public static void BFS(Graph g, int s, int t){
        int n = g.nodeCount();
        boolean[] visit = new boolean[n]; //biến đánh dấu đi qua 1 đỉnh
        int[] prev = new int[n]; //đỉnh cha
        Arrays.fill(prev, -1);

        IntQueue q = new IntQueue(n); // hàng đợi để duyệt loang
        visit[s] = true;
        q.addElement(s);

        while(!q.isQueueEmpty()){
            int u = q.removeFrontQueue(); // lấy đỉnh đầu ra xét
            if(u == t){
                break; // trùng với đích đến thì break
            }
            for(Graph.Node e = g.neighbors(u); e != null; e = e.next) // duyệt hết các đường nối từ u (đi theo danh sách liên kết)
                {
                int v = e.v; // đỉnh nối với u
                if(!visit[v]){
                    visit[v] = true; // đánh dấu đi qua
                    prev[v] = u; // lưu đỉnh đằng trước u
                    q.addElement(v); // thêm v vào queue
                }
            }
        }
        if(!visit[t]){
            System.out.println("Khong tim thay duong");
            return;
        }

        String way = "" + t;
        int count = 0;
        for(int v = prev[t]; v != -1; v = prev[v]) // vòng lặp đi từ cuối lên đầu để đếm số đường đi
            {
            way = v + "->" + t;
            count++;
        }
        System.out.println("Duong di: "+ way);
        System.out.println("So doan: "+ count);
    }
    public static void viaPoint(Graph g, int s, int m, int t){
        int n = g.nodeCount();
        // chạy dijkstra từ đầu đến điểm bắt buộc
        double[] way1 = new double[n];
        int[] prev1 = new int[n];
        runDijkstra(g, s, m, way1, prev1);

        // chạy dijkstra từ điểm bắt buộc đến cuối
        double[] way2 = new double[n];
        int[] prev2 = new int[n];
        runDijkstra(g, m, t, way2, prev2);
        if(way1[m] == Double.POSITIVE_INFINITY || way2[t] == Double.POSITIVE_INFINITY){
            System.out.println("Khong tim that duong");
            return;
        }

        String way = "" + t;
        for(int v = prev2[t]; v !=-1; v = prev2[v]) // vòng lặp duyệt từ cuối tới điểm bắt buộc 
            {
            way = v + "->" + way;
        }

        for(int v = prev1[m]; v != -1; v = prev1[v]) // vòng lặp duyệt từ điểm bắt buộc lên điểm đầu
            {
            way = v + "->" + way;
        }

        System.out.println("Duong di: " + way);
        System.out.println("Do dai: " + (way1[m] + way2[t]) + "km");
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
