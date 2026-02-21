import java.util.ArrayList;
import java.util.List;

public class ChangeLayer {
    Object layerName;
    List<Observer> observers = new ArrayList<>();
    public void addObserver(Observer observer){
        observers.add(observer);
    }
    public void removeObserver(Observer observer){
        observers.remove(observer);
    }
    public void notifyAllObservers(){
        for(Observer observer : observers){
            observer.changeLayer(layerName);
        }
    }
    public void changeLayer(Object layerName){
        this.layerName = layerName;
        notifyAllObservers();
    }
}
