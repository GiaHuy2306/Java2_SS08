package smartHome.factory;

public class FanFactory extends DeviceFactory {
    public Device createDevice() {
        System.out.println("Tạo quạt");
        return new Fan();
    }
}