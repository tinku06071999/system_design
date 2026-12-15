package DesignPatterns.ObserverDesignPattern.ObserveAble;

import DesignPatterns.ObserverDesignPattern.Observer.NotificationAlertObserver;

import java.util.ArrayList;
import java.util.List;

public class IphoneObserverAbleImpl implements StockObserverAble {
    private List<NotificationAlertObserver> list = new ArrayList<>();


    private  int count = 10;
    private int prize = 140000;
    private int discount = 10;

    @Override
    public void add(NotificationAlertObserver obj){
        list.add(obj);
    }
    @Override
    public void remove(NotificationAlertObserver obj){
        list.remove(obj);
    }
    @Override
    public void notifyObserver(){
        for (NotificationAlertObserver observer : list){
            observer.update();
        }
    }
    @Override
    public void setCount(int count ){
        if (count != this.count){
            this.count = count;
            notifyObserver();
        }
    }

    @Override
    public int getData() {
        return this.discount;
    }
}
