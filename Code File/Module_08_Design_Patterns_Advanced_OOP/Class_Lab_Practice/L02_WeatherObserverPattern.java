// Module 8 — Class Lab Q2: Observer Design Pattern - Lab
// CodeChef URL: https://www.codechef.com/practice/course/advanced-java/DPATTERN/problems/DPATTERNLAB3
// Copy-Paste Note: Copy ONLY the marked block into CodeChef's locked/named editor tab.

import java.util.ArrayList;
import java.util.List;

class Codechef {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation("NorthStation");
        Smartphone phone = new Smartphone();
        station.attach(phone);
        station.attach(phone); // duplicate ignored
        station.notifyObservers();
        station.detach(phone);
        station.notifyObservers();
    }
}

// Provided by CodeChef environment (do not duplicate if Observer.java already exists)
interface Observer {
    void update(WeatherStation subject);
}

// === COPY INTO CODECHEF FILE 1: Smartphone.java - START ===
class Smartphone implements Observer {
    @Override
    public void update(WeatherStation subject) {
        System.out.println("Smartphone user notified by " + subject.getName());
    }
}
// === COPY INTO CODECHEF FILE 1: Smartphone.java - END ===

// === COPY INTO CODECHEF FILE 2: WeatherStation.java - START ===
class WeatherStation {
    private String name;
    private List<Observer> observers;

    public WeatherStation(String name) {
        this.name = name;
        this.observers = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void attach(Observer observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void detach(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this);
        }
    }
}
// === COPY INTO CODECHEF FILE 2: WeatherStation.java - END ===
