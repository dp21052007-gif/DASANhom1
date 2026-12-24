import java.util.NoSuchElementException;
public class IntQueue {
    private int[] data; // lưu các phần tử ID của các đỉnh trong đồ thị
    private int frontQueue; // vị trí của phần tử đầu hàng đợi
    private int size; // số lượng phần tử đang có trong queue

    /// khởi tạo sức chứa ban đầu (mặc định 16 nếu capacity < 1)
    public IntQueue(int capacity){
        if(capacity < 1){
            capacity = 16;
        }
        this.data = new int[capacity];
        this.frontQueue = 0;
        this.size = 0;
    }

    //kiểm tra queue rỗng?
    public boolean isQueueEmpty(){
        return size == 0;
    }

    // trả về số lượng phần tử trong Queue
    public int size(){
        return size;
    }

    //tăng gấp đôi chỗ trống trong queue
    private void grow(){
        int[] newData = new int[data.length * 2]; //cấp phát gấp đôi vùng nhớ từ queue cũ
        for(int i = 0; i < size; i++){
            int oldQueue = (frontQueue + i) % data.length; // tìm vị trí thật của i trong oldQueue
            newData[i] = data[oldQueue];
        }
        data = newData;
        frontQueue = 0;
    }

    //thêm phần tử x vào queue
    public void addElement(int x){
        if(size == data.length){
            grow(); //trường hợp mảng đầy thì nhân đôi chỗ chứa
        }
        int backQueue = (frontQueue + size) % data.length;
        data[backQueue] = x;
        size++;
    }

    // lấy và xóa phần tử đầu trong Queue
    public int removeFrontQueue(){
        if(size == 0){
            throw new NoSuchElementException("Hang cho rong");
        }
        int value = data[frontQueue];
        frontQueue = (frontQueue + 1) % data.length; //đẩy phần tử đầu lên 1 ô, chia lấy dư giúp khi frontQueue đang cuối mảng +1 thì sẽ về lại ô 0 thay vì tràn
        size--;
        return value;
    }
}