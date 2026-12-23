public class TestIntQueue{
    public static void main(String[] args){
        IntQueue q = new IntQueue(4);
        q.addElement(10);
        q.addElement(20);
        q.addElement(30);
        
        System.out.println("Xoa phan tu thu nhat: "+ q.removeFrontQueue());
        System.out.println("Xoa phan tu thu hai: " + q.removeFrontQueue());

        //Test grow
        q.addElement(40);
        q.addElement(50);
        q.addElement(60);
        q.addElement(70);
        System.out.println("Hang cho moi: ");
        while(!q.isQueueEmpty()){
            System.out.println(q.removeFrontQueue()+ " ");
        }
        System.out.println();
    }
}