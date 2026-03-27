package LT03;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    private static ArrayList<Drink> menu = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== PHẦN MỀM QUẢN LÝ QUÁN CÀ PHÊ =====");
            System.out.println("1. Thêm món vào Menu");
            System.out.println("2. Hiển thị Menu");
            System.out.println("3. Áp dụng mã giảm giá toàn Menu");
            System.out.println("4. Xóa món khỏi danh mục");
            System.out.println("5. Thống kê (Trung bình giá)");
            System.out.println("6. Thoát");
            System.out.print("Vui lòng chọn chức năng: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addDrink();
                    break;
                case "2":
                    displayMenu();
                    break;
                case "3":
                    applyPromo();
                    break;
                case "4":
                    deleteDrink();
                    break;
                case "5":
                    calculateAverage();
                    break;
                case "6":
                    System.out.println("Đã đóng phần mềm. Chúc một ngày tốt lành!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng thử lại!");
            }
        }
    }

    private static void addDrink() {
        System.out.print("Chọn loại đồ uống (1 - Cà phê, 2 - Trà trái cây): ");
        String type = scanner.nextLine();

        System.out.print("Nhập ID món: "); String id = scanner.nextLine();
        System.out.print("Nhập Tên món: "); String name = scanner.nextLine();
        System.out.print("Nhập Giá tiền: ");
        double price = Double.parseDouble(scanner.nextLine());

        if (type.equals("1")) {
            menu.add(new Coffee(id, name, price));
            System.out.println("Đã thêm Cà phê vào menu!");
        } else if (type.equals("2")) {
            menu.add(new FruitTea(id, name, price));
            System.out.println("Đã thêm Trà trái cây vào menu!");
        } else {
            System.out.println("Loại đồ uống không hợp lệ.");
        }
    }

    private static void displayMenu() {
        if (menu.isEmpty()) {
            System.out.println("Menu hiện đang trống.");
            return;
        }
        System.out.println("\n--- THỰC ĐƠN CỦA QUÁN ---");
        for (Drink drink : menu) {
            // Sử dụng getter để lấy thông tin do thuộc tính đã bị private
            System.out.printf("[%s] %-15s | Giá: %,.0f VND\n",
                    drink.getId(), drink.getName(), drink.getPrice());
            // Đa hình: Tự động in ra cách pha chế tương ứng
            drink.prepare();
        }
    }

    private static void applyPromo() {
        if (menu.isEmpty()) {
            System.out.println("Menu trống, không thể áp dụng giảm giá.");
            return;
        }
        System.out.print("Nhập phần trăm giảm giá (VD: 10 cho 10%): ");
        double percent = Double.parseDouble(scanner.nextLine());

        for (Drink drink : menu) {
            // Duyệt danh sách và ép kiểu ngầm định về IPromotion để gọi hàm giảm giá
            drink.applyDiscount(percent);
        }
        System.out.println("Đã áp dụng giảm giá " + percent + "% cho toàn bộ menu!");
    }

    private static void deleteDrink() {
        System.out.print("Nhập ID món cần xóa: ");
        String idToDelete = scanner.nextLine();

        boolean isRemoved = menu.removeIf(drink -> drink.getId().equalsIgnoreCase(idToDelete));

        if (isRemoved) {
            System.out.println("Đã xóa món thành công.");
        } else {
            System.out.println("Không tìm thấy món với ID đã nhập.");
        }
    }

    private static void calculateAverage() {
        if (menu.isEmpty()) {
            System.out.println("Menu trống, không thể tính toán.");
            return;
        }

        double total = 0;
        for (Drink drink : menu) {
            total += drink.getPrice();
        }

        double average = total / menu.size();
        System.out.printf("\nTổng giá tiền trung bình của các món trong menu là: %,.0f VND\n", average);
    }
}
