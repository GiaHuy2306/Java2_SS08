package smartHome.observer;

public class FanObserver implements Observer {
    public void update(int temp) {
        if (temp < 20) {
            System.out.println("Quạt: TẮT");
        } else if (temp <= 25) {
            System.out.println("Quạt: Chạy vừa");
        } else {
            System.out.println("Quạt: Chạy mạnh");
        }
    }
}
