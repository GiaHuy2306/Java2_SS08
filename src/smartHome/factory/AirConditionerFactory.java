package smartHome.factory;

public class AirConditionerFactory extends AirConditioner {
    public Device createDevice() {
        System.out.println("Tạo điều hòa");
        return new AirConditioner();
    }
}
