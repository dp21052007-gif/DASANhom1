import java.util.Scanner;
public class Main {
    private static Scanner sc = new Scanner(System.in);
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
        String A = checkInput("Hay nhap dia diem A: ");
        String B = checkInput("Hay nhap dia diem B: ");
        double distance = checkDistance("Hay nhap khoang cach (km): ");
        System.out.printf("Cap nhat duong di: ")

    }
    
    public static void main(String[] args){
        // TODO (Nguoi 1): Graph g = new Graph();
        System.out.println("Chuong trinh ban do tim duong");
        while(true){
            printMenu();
            System.out.print("Chon 1 so (0-7): ");
            String choice = sc.nextLine().trim();

        }
    }
}
