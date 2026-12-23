import java.util.Arrays;

public class MinHeap {
    private int[] nodes = new int[6];
    private double[] keys = new double[6];
    private int size = 0;

    public boolean isEmpty(){
        return size == 0;
    }

    private void swap(int i , int j){
        int n = nodes[i];
        nodes[i] = nodes[j];
        nodes[j] = n;

        double k = keys[i];
        keys[i] = keys[j];
        keys[j] = k;
    }

    public void insert(int node, double key){
        //đầy thì nhân đôi mảng
        if(size == nodes.length){
            nodes = Arrays.copyOf(nodes, size*2);
            keys = Arrays.copyOf(keys, size*2);
        }
        //Đặt phần tử vào cuối mảng
        nodes[size] = node;
        keys[size] = key;
        size++;
        //Đặt phần tử về đúng vị trí
        siftup(size - 1);
    }

    private void siftup(int i){
        while(i > 0){
            int parent = (i - 1) / 2;
            if(keys[i] >= keys[parent]) break;
            swap(i, parent);
            i = parent;
        }
    }

    public double minkey(){
        if(size == 0) throw new IllegalStateException("Heap rong");
        return keys[0];
    }

    public int extractMin(){
        //IllegalStateException là ngoại lệ (runtime exception) có sẵn trong Java, dùng khi trạng thái hiện tại của đối tượng không hợp lệ để thực hiện lời gọi hàm.
        if(size == 0) throw new IllegalStateException("Heap rong");
        
        int minNode = nodes[0];
        size--;
        nodes[0] = nodes[size];
        keys[0] = keys[size];
        siftdown(0);
        return minNode;
    }

    private void siftdown(int i){
        while(true){
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;

            if(left < size && keys[left] < keys[smallest]) smallest = left;
            if(right < size && keys[right] < keys[smallest]) smallest = right;
            if(smallest == i) break;
            swap(i, smallest);
            i = smallest;
        }
    }

    /* test MinHeap
    public static void main(String[] args) {
        MinHeap h = new MinHeap();
        h.insert(0, 5);
        h.insert(1, 3);
        h.insert(2, 8);
        h.insert(3, 1);
        for (int i = 0; i < h.size; i++) System.out.print(h.keys[i] + " ");
    }
    */
}
