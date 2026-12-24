import java.io.IOException;
import java.util.List;
import java.util.Scanner;
public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static Graph g = new Graph();
    private static void printMenu(){
        System.out.println("Cac lua chon cua chuong trinh");
        System.out.println("1. Doc ban do tu file");
        System.out.println("2. Them / cap nhat doan duong");
        System.out.println("3. Xoa doan duong");
        System.out.println("4. Tim duong ngan nhat theo km (Dijkstra)");
        System.out.println("5. Tim duong it chang nhat (BFS)");
        System.out.println("6. Tim duong qua diem bat buoc (s -> m -> t)");
        System.out.println("7. Hien thi ban do hien tai");
        System.out.println("0. Thoat");
    }

    private static String checkInput(String prompt){
        while(true){
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if(!input.isEmpty()){
                return input;
            }
            System.out.println("Khong duoc de trong hay nhap lai");
        }
    }

    private static double checkDistance(String prompt){
        while(true){
            System.out.println(prompt);
            String input = sc.nextLine().trim();
            try {
                double value = Double.parseDouble(input); // ép kiểu từ String sang double
                if(value >= 0){
                    return value;
                }
                System.out.println("Khoang cach khong duoc mang gia tri am hay nhap lai gia tri");
            }catch(NumberFormatException e) // nếu giá trị vào không phải số
            {
                System.out.println("Gia tri khong dung hay nhap lai mot so");
            }
        }
    }

    private static void readMap(){
        String fileMap = checkInput("hay nhap link file map: ");
        // TODO (Nguoi 1): goi g.loadFromFile(filePath) trong try-catch IOException
        System.out.println("map: "+ fileMap);
    }

    private static void Add_Update_Map(){
        String A = checkInput("Hay nhap ten diem A: ");
        String B = checkInput("Hay nhap ten diem B: ");
        double distance = checkDistance("Hay nhap khoang cach (km): ");
        // TODO (Nguoi 1): int u = g.addNode(a); int v = g.addNode(b); g.addRoad(u, v, w);
        System.out.println("Them duong tu " + A + " den " + B + ", khoang cach: " + distance + " km");
    }

    private static void removeMap(){
        String A = checkInput("Nhap ten diem A: ");
        String B = checkInput("Nhap ten diem B: ");
        // TODO (Nguoi 2): goi PathFinder.dijkstra(g, s, t) va in ket qua
        System.out.println("Xoa duong tu " + A + " den " + B);
    }

    private static void BFS(){
        String start = checkInput("Nhap diem xuat phat: ");
        String end = checkInput("Nhap diem ket thuc: ");
        int s = g.getId(start);
        int t = g.getId(end);
        if (s == -1 || t == -1) {
            System.out.println("Khong tim thay dia diem");
            return;
        }
        PathFinder.BFS(g, s, t);
    }

    private static void viaPoint(){
        String start = checkInput("Nhap diem xuat phat: ");
        String point = checkInput("Nhap diem phai di qua: ");
        String end = checkInput("Nhap diem ket thuc: ");
        int s = g.getId(start);
        int m = g.getId(point);
        int t = g.getId(end);
        if (s == -1 || m == -1 || t == -1) {
            System.out.println("Khong tim thay dia diem");
            return;
        }
        PathFinder.viaPoint(g, s, m, t);
    
}
    private static void printGraph(){
        // TODO (Nguoi 1): goi g.printGraph()
        System.out.println("Hien thi ban do");
    }
    private static void Dijkstra() {
        String start = checkInput("Nhap diem xuat phat: ");
        String end = checkInput("Nhap diem dich: ");

        // TODO (Nguoi 2): goi PathFinder.dijkstra(g, s, t) va in ket qua
        System.out.printf("Tim duong ngan nhat (km): %s -> %s%n", start, end);
    }
    
    public static void main(String[] args){
        // TODO (Nguoi 1): Graph g = new Graph();
        System.out.println("Chuong trinh ban do tim duong");
        while(true){
            printMenu();
            System.out.print("Chon 1 so (0-7): ");
            String choice = sc.nextLine().trim();
            
            switch(choice){
                case "1":
                    readMap();
                    break;
                case "2":
                    Add_Update_Map();
                    break;
                case "3":
                    removeMap();
                    break;
                case "4":
                    Dijkstra();
                    break;
                case "5":
                    BFS();
                    break;
                case "6":
                    viaPoint();
                    break;
                case "7":
                    printGraph();
                    break;
                case "0":
                    System.out.println("Tam biet");
                    sc.close();
                    return;
                default:
                System.out.println("So khong hop le Hay nhap lai");
            }
        }
    }
}
