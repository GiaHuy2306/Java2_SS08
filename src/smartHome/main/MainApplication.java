package smartHome.main;

import smartHome.adapter.OldThermometer;
import smartHome.adapter.TemperatureSensor;
import smartHome.adapter.ThermometerAdapter;
import smartHome.command.LightOnCommand;
import smartHome.command.RemoteControl;
import smartHome.facade.SmartHomeFacade;
import smartHome.factory.*;
import smartHome.observer.FanObserver;
import smartHome.observer.Humidifier;
import smartHome.observer.TemperatureSensorImpl;
import smartHome.singleton.HardwareConnection;

public class MainApplication {
    public static void main(String[] args) {

        // Singleton
        HardwareConnection.getInstance();

        // Factory
        DeviceFactory factory = new LightFactory();
        Light light = (Light) factory.createDevice();

        // Command
        RemoteControl remote = new RemoteControl();
        remote.setCommand(1, new LightOnCommand(light));
        remote.press(1);
        remote.undo();

        // Adapter
        TemperatureSensor sensor = new ThermometerAdapter(new OldThermometer());
        System.out.println("Temp: " + sensor.getTemperatureCelsius());

        // Observer
        TemperatureSensorImpl subject = new TemperatureSensorImpl();
        subject.attach(new FanObserver());
        subject.attach(new Humidifier());
        subject.setTemp(30);

        // Facade
        SmartHomeFacade facade = new SmartHomeFacade(
                new Light(),
                new Fan(),
                new AirConditioner()
        );
        facade.leaveHome();
    }
}
