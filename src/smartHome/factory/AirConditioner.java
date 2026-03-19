package smartHome.factory;

public class AirConditioner implements Device {
    private int temp = 25;

    @Override
    public void turnOn() {
        System.out.println("Điều hòa: Bật");
    }

    @Override
    public void turnOff() {
        System.out.println("Điều hòa: Tắt");
    }

    public void setTemperature(int temp) {
        this.temp = temp;
        System.out.println("Điều hòa: Nhiệt độ = " + temp);
    }

    public int getTemperature() {
        return temp;
    }
}
