package smartHome.factory;

public class LightFactory extends DeviceFactory {
    public Device createDevice() {
        System.out.println("Tạo đèn");
        return new Light();
    }
}