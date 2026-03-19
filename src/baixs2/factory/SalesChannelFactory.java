package baixs2.factory;

import baixs2.discount.DiscountStrategy;
import baixs2.notification.NotificationService;
import baixs2.payment.PaymentMethod;

public interface SalesChannelFactory {
    DiscountStrategy createDiscountStrategy();
    PaymentMethod createPaymentMethod();
    NotificationService createNotificationService();
}
