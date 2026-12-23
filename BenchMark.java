import java.io.*;
import java.util.Arrays;
import java.util.PriorityQueue;

public class BenchMark {
    // Chay lai gen_map.py neu xuat hien loi ko run duoc BenchMark.java  | Error nhu nay: Exception in thread "main" java.io.FileNotFoundException: map_1000.csv (The system cannot find the file specified)

    // phan tu trong PriorityQueue
    static class Item implements Comparable<Item> {
        int node;
        double dist;

        Item(int node, double dist) {
            this.node = node;
            this.dist = dist;
        }

        public int compareTo(Item other) {
            return Double.compare(dist, other.dist);   // dist nho hon ra truoc
        }
    }

    // 1. Dijkstra tu viet (MinHeap + PathFinder cua nhom)
    static double[] heapDijkstra(Graph g, int s) {
        double[] dist = new double[g.nodeCount()];
        int[] prev = new int[g.nodeCount()];
        PathFinder.runDijkstra(g, s, -1, dist, prev);  // t = -1: tinh den moi dinh
        return dist;
    }

    // 2. Dijkstra dung PriorityQueue cua Java
    static double[] pqDijkstra(Graph g, int s) {
        double[] dist = new double[g.nodeCount()];
        Arrays.fill(dist, Double.POSITIVE_INFINITY);
        dist[s] = 0;

        PriorityQueue<Item> queue = new PriorityQueue<>();
        queue.add(new Item(s, 0));

        while (!queue.isEmpty()) {
            Item item = queue.poll();
            int u = item.node;
            if (item.dist > dist[u]) continue;      // phan tu cu, bo qua

            for (Graph.Node e = g.neighbors(u); e != null; e = e.next) {
                double newDist = dist[u] + e.w;
                if (newDist < dist[e.v]) {
                    dist[e.v] = newDist;
                    queue.add(new Item(e.v, newDist));
                }
            }
        }
        return dist;
    }

    // 3. Dijkstra dung mang, O(V^2)
    static double[] arrayDijkstra(Graph g, int s) {
        int n = g.nodeCount();
        double[] dist = new double[n];
        boolean[] visited = new boolean[n];
        Arrays.fill(dist, Double.POSITIVE_INFINITY);
        dist[s] = 0;

        for (int step = 0; step < n; step++) {
            // tim dinh chua xet co dist nho nhat
            int u = -1;
            for (int i = 0; i < n; i++) {
                if (!visited[i] && (u == -1 || dist[i] < dist[u])) {
                    u = i;
                }
            }
            visited[u] = true;

            for (Graph.Node e = g.neighbors(u); e != null; e = e.next) {
                if (dist[u] + e.w < dist[e.v]) {
                    dist[e.v] = dist[u] + e.w;
                }
            }
        }
        return dist;
    }

    // type: 0 = heap, 1 = PriorityQueue, 2 = mang
    static double[] run(Graph g, int type) {
        if (type == 0) return heapDijkstra(g, 0);
        if (type == 1) return pqDijkstra(g, 0);
        return arrayDijkstra(g, 0);
    }

    // thoi gian trung binh 5 lan (ms)
    static double measure(Graph g, int type) {
        run(g, type);       // khoi dong JVM: chay 1 lan, bo ket qua

        long total = 0;
        for (int i = 0; i < 5; i++) {
            long start = System.nanoTime();
            run(g, type);
            total += System.nanoTime() - start;
        }
        return total / 5.0 / 1000000;
    }

    public static void main(String[] args) throws IOException {
        System.out.println("So luong CPU: " + Runtime.getRuntime().availableProcessors());
        System.out.println("He dieu hanh: " + System.getProperty("os.name"));
        System.out.println("Java: " + System.getProperty("java.version"));

        int[] sizes = {1000, 10000, 100000, 1000000};
        double[] oldTime = new double[3];       // thoi gian cua kich thuoc truoc
        PrintWriter csv = new PrintWriter("results.csv", "UTF-8");
        csv.println("V,heap,pq,array");

        System.out.printf("%8s | %18s | %18s | %18s%n",
                "V", "Heap ms (ty le)", "PQ ms (ty le)", "Mang ms (ty le)");

        for (int n : sizes) {
            Graph g = new Graph();
            g.load("map_" + n + ".csv");        // do thi do gen_map.py sinh ra

            System.out.printf("%8d", n);
            String row = "" + n;
            double[] first = null;              // ket qua de so sanh

            for (int type = 0; type < 3; type++) {
                if (type == 2 && n > 20000) {   // mang chi chay khi n <= 20000
                    System.out.printf(" | %18s", "-");
                    row += ",";
                    continue;
                }

                double time = measure(g, type);

                // kiem tra cac thuat toan cho cung khoang cach
                double[] result = run(g, type);
                if (first == null) {
                    first = result;
                } else if (!Arrays.equals(first, result)) {
                    System.out.println("\nLOI: ket qua khac nhau!");
                    csv.close();
                    return;
                }

                String ratio = "-";
                if (oldTime[type] > 0) {
                    ratio = String.format("x%.1f", time / oldTime[type]);
                }
                System.out.printf(" | %9.3f %8s", time, ratio);
                row += "," + time;
                oldTime[type] = time;
            }
            System.out.println();
            csv.println(row);
        }
        csv.close();
        System.out.println("Ket thuc chuong trinh");
    }
}
