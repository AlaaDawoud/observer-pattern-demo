 import java.util.ArrayList;
 import java.util.List;
 public class MessageBoard implements Subject {
    private final List<Observer> observers = new ArrayList<>();
    @Override
    public void addObserver(Observer o) {
        observers.add(o);
    }
    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }
    @Override
    public void notifyObservers(String message) {
        for (Observer o : observers) {
            o.update(message);
        }
    }
    public void post(String message) {
        System.out.println("[Board] " + message);
        notifyObservers(message);
    }
 }