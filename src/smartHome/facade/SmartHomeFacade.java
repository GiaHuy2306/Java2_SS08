package smartHome.facade;

import smartHome.factory.AirConditioner;
import smartHome.factory.Fan;
import smartHome.factory.Light;

public class SmartHomeFacade {
    private Light light;
    private Fan fan;
    private AirConditioner ac;

    public SmartHomeFacade(Light l, Fan f, AirConditioner a) {
        this.light = l;
        this.fan = f;
        this.ac = a;
    }

    public void leaveHome() {
        light.turnOff();
        fan.turnOff();
        ac.turnOff();
    }

    public void sleepMode() {
        light.turnOff();
        ac.setTemperature(28);
        fan.turnOn();
    }
}