package smartHome.observer;

import java.util.ArrayList;
import java.util.List;

public class TemperatureSensorImpl implements Subject {
    private List<Observer> list = new ArrayList<>();
    private int temp;

    public void attach(Observer o) {
        list.add(o);
    }

    public void notifyObservers() {
        for (Observer o : list) {
            o.update(temp);
        }
    }

    public void setTemp(int t) {
        this.temp = t;
        System.out.println("Cảm biến: " + t);
        notifyObservers();
    }
}
