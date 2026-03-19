package baixs2.main;

import baixs2.factory.MobileAppFactory;
import baixs2.factory.POSFactory;
import baixs2.factory.SalesChannelFactory;
import baixs2.factory.WebsiteFactory;
import baixs2.service.OrderService;

import java.util.Scanner;

public class MainApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Chọn kênh:");
        System.out.println("1. Website");
        System.out.println("2. Mobile");
        System.out.println("3. POS");

        int choice = Integer.parseInt(scanner.nextLine());

        SalesChannelFactory factory = null;

        switch (choice) {
            case 1:
                factory = new WebsiteFactory();
                System.out.println("Bạn chọn Website");
                break;
            case 2:
                factory = new MobileAppFactory();
                System.out.println("Bạn chọn Mobile");
                break;
            case 3:
                factory = new POSFactory();
                System.out.println("Bạn chọn POS");
                break;
        }

        OrderService service = new OrderService(factory);

        System.out.print("Nhập giá: ");
        double price = Double.parseDouble(scanner.nextLine());

        System.out.print("Nhập số lượng: ");
        int qty = Integer.parseInt(scanner.nextLine());

        service.processOrder(price, qty);
    }
}
