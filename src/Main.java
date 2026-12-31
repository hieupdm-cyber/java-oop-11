abstract class Order {
    String id;

    public Order(String id) {
        this.id = id;
    }

    abstract public double calculateFee();

    public void addVoucher(String code, double extraDiscount) {
        System.out.println("Code: " + code + ", Extra Discount: " + extraDiscount);
    }

    public void addVoucher(String code) {
        System.out.println("Code: " + code);
    }
}

class ExpressOrder extends Order {
    public ExpressOrder(String id) {
        super(id);
    }

    @Override
    public double calculateFee() {
        return 30000;
    }
}

class StandardOrder extends Order {
    public StandardOrder(String id) {
        super(id);
    }

    @Override
    public double calculateFee() {
        return 15000;
    }
}

public class Main {
    public static void main(String[] args) {
        Order[] orders = {
                new StandardOrder("STD_01"),
                new ExpressOrder("EXP_01"),
                new StandardOrder("STD_02"),
                new ExpressOrder("EXP_02")
        };
        for (Order order : orders) {
            System.out.println(order.calculateFee());
            order.addVoucher("WELCOME10");
        }
    }
}

// Before Refactor
// Test 1 - Đơn hỏa tốc: 30000.0
// Test 2 - Đơn hỏa tốc (Bị lỗi): 15000.0

// After Refactor
// Test 1 - Đơn hỏa tốc: 30000.0
// Test 2 - Đơn hỏa tốc: 30000.0
// Code: WELCOME10, Extra Discount: 5.0
// Code: WELCOME10, Extra Discount: 15.0

// Using Polymorphism
// 15000.0
// Code: WELCOME10
// 30000.0
// Code: WELCOME10
// 15000.0
// Code: WELCOME10
// 30000.0
// Code: WELCOME10