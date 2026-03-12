

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductManager manager = new ProductManager();

        int choice;

        do {

            System.out.println("========= PRODUCT MANAGEMENT SYSTEM =========");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhật số lượng theo ID");
            System.out.println("4. Xóa sản phẩm hết hàng");
            System.out.println("5. Thoát");
            System.out.println("=============================================");
            System.out.print("Lựa chọn của bạn: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    try {

                        System.out.print("Nhập ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nhập tên: ");
                        String name = sc.nextLine();

                        System.out.print("Nhập giá: ");
                        double price = sc.nextDouble();

                        System.out.print("Nhập số lượng: ");
                        int quantity = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nhập danh mục: ");
                        String category = sc.nextLine();

                        Product p = new Product(id, name, price, quantity, category);

                        manager.addProduct(p);

                        System.out.println("Thêm sản phẩm thành công!");

                    } catch (InvalidProductException e) {
                        System.out.println("Lỗi: " + e.getMessage());
                    }

                    break;

                case 2:
                    manager.displayProducts();
                    break;

                case 3:
                    try {

                        System.out.print("Nhập ID sản phẩm: ");
                        int id = sc.nextInt();

                        System.out.print("Nhập số lượng mới: ");
                        int quantity = sc.nextInt();

                        manager.updateQuantity(id, quantity);

                        System.out.println("Cập nhật thành công!");

                    } catch (InvalidProductException e) {
                        System.out.println("Lỗi: " + e.getMessage());
                    }

                    break;

                case 4:
                    manager.deleteOutOfStock();
                    break;

                case 5:
                    System.out.println("Thoát chương trình...");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 5);
    }
}