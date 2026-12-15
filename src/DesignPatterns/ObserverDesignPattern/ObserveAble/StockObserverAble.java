package DesignPatterns.ObserverDesignPattern.ObserveAble;

import DesignPatterns.ObserverDesignPattern.Observer.NotificationAlertObserver;

public interface StockObserverAble {
    public void add(NotificationAlertObserver obj);
    public void remove(NotificationAlertObserver obj);
    public void notifyObserver();
    void setCount(int count );
    public int getData();

}
