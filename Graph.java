import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class Graph {
    public static class Node {
        public final int v;
        public double w;
        public Node next;

        Node(int v, double w, Node next) {
            this.v = v;     // dinh ke
            this.w = w;     // do dai doan duong (km)
            this.next = next;       // nut phia sau, null neu het
        }
    }

    private String[] names = new String[16];        // id -> ten
    private Node[] ke = new Node[16];       
    private final HashMap<String, Integer> index = new HashMap<>();     // ten chuan hoa -> id
    private int n = 0;      // so dinh
    private int m = 0;      // so doan duong

    private static String normalize(String name) {
        return name.trim().toLowerCase(Locale.ROOT);
    }

    public int addNode(String name) {
        String key = normalize(name);
        if (key.isEmpty()) throw new IllegalArgumentException("Ten dia diem rong");
        Integer old = index.get(key);
        if (old != null) return old;
        if (n == names.length) {
            names = Arrays.copyOf(names, n * 2);
            ke = Arrays.copyOf(ke, n * 2);
        }
        names[n] = name.trim();
        index.put(key, n);
        return n++;
    }

    public int getId(String name) {
        return index.getOrDefault(normalize(name), -1);
    }

    public String getName(int id) {
        checkId(id);
        return names[id];
    }

    public int nodeCount() { return n; }

    public int roadCount() { return m; }

    public Node neighbors(int u) {
        checkId(u);
        return ke[u];
    }

    private void checkId(int id) {
        if (id < 0 || id >= n) throw new IllegalArgumentException("id khong hop le: " + id);
    }

    public Node findEdge(int u, int v) {
        checkId(u);
        checkId(v);
        for (Node p = ke[u]; p != null; p = p.next) {
            if (p.v == v) return p;
        }
        return null;
    }

    public boolean addRoad(int u, int v, double w) {
        checkId(u);
        checkId(v);
        if (u == v || !isValidWeight(w)) return false;
        if (updateRoad(u, v, w)) return false;
        ke[u] = new Node(v, w, ke[u]);
        ke[v] = new Node(u, w, ke[v]);
        m++;
        return true;
    }

    public boolean updateRoad(int u, int v, double w) {
        if (!isValidWeight(w))return false;
        Node uv = findEdge(u, v);
        if (uv == null) return false;
        uv.w = w;
        findEdge(v, u).w = w;
        return true;
    }

    public boolean removeRoad(int u, int v) {
        if (findEdge(u, v) == null) return false;
        unlink(u, v);
        unlink(v, u);
        m--;
        return true;
    }

    private void unlink(int from, int to) {
        Node dummy = new Node(-1, 0, ke[from]);
        for (Node p = dummy; p.next != null; p = p.next) {
            if (p.next.v == to) {
                p.next = p.next.next;       // bo qua nut can xoa
                break;
            }
        }
        ke[from] = dummy.next;      // head co the da thay doi
    }

    private static boolean isValidWeight(double w) {
        return Double.isFinite(w) && w >= 0;        // loai NaN, Infinity, So am
    }

    public List<String> load(String path) throws IOException {
        List<String> errors = new ArrayList<>();
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(new FileInputStream(path), StandardCharsets.UTF_8))) {
            String line;
            int row = 0;
            while ((line = in.readLine()) != null) {
                row++;
                line = line.replace("\uFEFF", "").trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                String[] p = line.split(",", -1);
                if (p.length != 3) {
                    errors.add("Dong " + row + ": can dung 3 cot");
                    continue;
                }
                String a = p[0].trim(), b= p[1].trim();
                if (a.isEmpty() || b.isEmpty()) {
                    errors.add("Dong "+ row + ": thieu ten dia diem");
                    continue;
                }
                double w;
                try {
                    w = Double.parseDouble(p[2].trim());
                } catch (NumberFormatException ex) {
                    errors.add("Dong " + row + ": khoang cach khong phai la so");
                    continue;
                }
                if (!isValidWeight(w)) {
                    errors.add("Dong " + row + ": khoang cach phai la so khong am");
                    continue;
                }
                if (normalize(a).equals(normalize(b))) {
                    errors.add("Dong " + row + ": hai dau duong trung nhau");
                    continue;
                }
                if (!addRoad(addNode(a), addNode (b), w)) {
                        errors.add("Dong " + row + ": duong bi lap, da cap nhat km");
                }
            }
        }
        return errors;
    }

    public void save(String path) throws IOException {
        try (PrintWriter out = new PrintWriter(path, "UTF-8")) {
            for (int u = 0; u < n; u++) {
                for (Node p = ke[u]; p != null; p = p.next) {
                    if (u < p.v) {
                        out.println(names[u] + "," + names[p.v] + "," + p.w);
                    }
                }
            }
            if (out.checkError()) throw new IOException("Ghi file that bai: " + path);
        }
    }
}
