package baixs2.discount;

public class FirstTimeDiscount implements DiscountStrategy {
    public double applyDiscount(double amount) {
        double discount = amount * 0.15;
        System.out.println("Giảm giá 15%: " + discount);
        return amount - discount;
    }
}
