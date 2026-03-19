package baixs2.factory;

import baixs2.discount.DiscountStrategy;
import baixs2.discount.FirstTimeDiscount;
import baixs2.notification.NotificationService;
import baixs2.notification.PushNotification;
import baixs2.payment.MomoPayment;
import baixs2.payment.PaymentMethod;

public class MobileAppFactory implements SalesChannelFactory {
    public DiscountStrategy createDiscountStrategy() {
        return new FirstTimeDiscount();
    }

    public PaymentMethod createPaymentMethod() {
        return new MomoPayment();
    }

    public NotificationService createNotificationService() {
        return new PushNotification();
    }
}
