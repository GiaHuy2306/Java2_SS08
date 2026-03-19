package smartHome.observer;

public class Humidifier implements Observer {
    public void update(int temp) {
        System.out.println("Máy tạo ẩm: Điều chỉnh theo " + temp);
    }
}
