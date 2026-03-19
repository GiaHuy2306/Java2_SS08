package baixs2.factory;

import baixs2.discount.DiscountStrategy;
import baixs2.discount.WebsiteDiscount;
import baixs2.notification.EmailNotification;
import baixs2.notification.NotificationService;
import baixs2.payment.CreditCardPayment;
import baixs2.payment.PaymentMethod;

public class WebsiteFactory implements SalesChannelFactory {
    public DiscountStrategy createDiscountStrategy() {
        return new WebsiteDiscount();
    }

    public PaymentMethod createPaymentMethod() {
        return new CreditCardPayment();
    }

    public NotificationService createNotificationService() {
        return new EmailNotification();
    }
}
