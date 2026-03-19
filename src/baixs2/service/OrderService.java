package baixs2.service;

import baixs2.discount.DiscountStrategy;
import baixs2.factory.SalesChannelFactory;
import baixs2.notification.NotificationService;
import baixs2.payment.PaymentMethod;

public class OrderService {
    private DiscountStrategy discount;
    private PaymentMethod payment;
    private NotificationService notification;

    public OrderService(SalesChannelFactory factory) {
        this.discount = factory.createDiscountStrategy();
        this.payment = factory.createPaymentMethod();
        this.notification = factory.createNotificationService();
    }

    public void processOrder(double price, int quantity) {
        double total = price * quantity;
        System.out.println("Tổng tiền: " + total);

        double afterDiscount = discount.applyDiscount(total);

        payment.pay(afterDiscount);

        notification.send("Đơn hàng thành công");
    }
}
