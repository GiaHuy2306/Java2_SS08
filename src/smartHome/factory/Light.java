package smartHome.factory;

public class Light implements Device {
    @Override
    public void turnOn() {
        System.out.println("Đèn: Bật");
    }

    @Override
    public void turnOff() {
        System.out.println("Đèn: Tắt");
    }
}
