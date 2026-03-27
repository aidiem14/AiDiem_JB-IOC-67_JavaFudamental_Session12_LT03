package LT03;

public abstract class Drink implements IPromotion {
    private String id;
    private String name;
    private double price;

    public Drink(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getter và Setter đóng vai trò là "cổng giao tiếp" an toàn
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price >= 0) { // Ví dụ về lợi ích của setter: kiểm tra dữ liệu hợp lệ
            this.price = price;
        } else {
            System.out.println("Lỗi: Giá tiền không thể âm!");
        }
    }

    public abstract void prepare();

    @Override
    public void applyDiscount(double percentage) {
        if (percentage > 0 && percentage <= 100) {
            this.price = this.price - (this.price * percentage / 100);
        }
    }
}
