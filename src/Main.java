import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();

        while (true){

            System.out.println("\n-------------- QUAN LY SAN PHAM --------------");
            System.out.println("1, Them moi san pham");
            System.out.println("2, Xem danh sach san pham");
            System.out.println("3, Cap nhat san pham");
            System.out.println("4, Xoa san pham");
            System.out.println("5, Thoat");
            System.out.println("-------------------------------------------------");
            System.out.println("Lua chon cua ban: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    System.out.println("1. Physical | 2. Digital");
                    int type = sc.nextInt();
                    sc.nextLine();

                    System.out.print("ID: ");
                    String id = sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print(type == 1 ? "Weight: " : "Size(MB): ");
                    double extra = sc.nextDouble();

                    Product p = ProductFactory.createProduct(type,id,name,price,extra);
                    db.addProduct(p);

                    System.out.println("Them thanh cong!");
                    break;

                case 2:
                    List<Product> list = db.getAll();
                    if (list.isEmpty()) {
                        System.out.println("Danh sach rong!");
                    }else{
                        list.forEach(Product::displayInfo);
                    }
                    break;
                case 3:
                    System.out.print("Nhap ID can nhap: ");
                    String upId = sc.nextLine();

                    System.out.print("Ten moi");
                    String newName = sc.nextLine();

                    System.out.print("Gia moi: ");
                    double newPrice = sc.nextDouble();

                    db.updateProduct(upId,newName,newPrice);
                    break;
                case 4:
                    System.out.println("Nhap ID can xoa: ");
                    String delId = sc.nextLine();

                    db.deleteProduct(delId);
                    System.out.println("Da xoa!");
                    break;

                case 5:
                    System.out.println("Thoat chuong trinh ...");
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}
