package baixs2.factory;

import baixs2.discount.DiscountStrategy;
import baixs2.discount.MemberDiscount;
import baixs2.notification.NotificationService;
import baixs2.notification.PrintReceipt;
import baixs2.payment.CODPayment;
import baixs2.payment.PaymentMethod;

public class POSFactory implements SalesChannelFactory {
    public DiscountStrategy createDiscountStrategy() {
        return new MemberDiscount();
    }

    public PaymentMethod createPaymentMethod() {
        return new CODPayment();
    }

    public NotificationService createNotificationService() {
        return new PrintReceipt();
    }
}