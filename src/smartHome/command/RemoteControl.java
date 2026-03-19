package smartHome.command;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class RemoteControl {
    private Map<Integer, Command> map = new HashMap<>();
    private Stack<Command> history = new Stack<>();

    public void setCommand(int slot, Command c) {
        map.put(slot, c);
    }

    public void press(int slot) {
        Command c = map.get(slot);
        if (c != null) {
            c.execute();
            history.push(c);
        }
    }

    public void undo() {
        if (!history.isEmpty()) {
            history.pop().undo();
        }
    }
}
