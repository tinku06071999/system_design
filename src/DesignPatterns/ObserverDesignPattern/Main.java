package DesignPatterns.ObserverDesignPattern;

import DesignPatterns.ObserverDesignPattern.ObserveAble.IphoneObserverAbleImpl;
import DesignPatterns.ObserverDesignPattern.ObserveAble.StockObserverAble;
import DesignPatterns.ObserverDesignPattern.Observer.EmailNotificationObserver;
import DesignPatterns.ObserverDesignPattern.Observer.MobileAlertNotificationObserver;
import DesignPatterns.ObserverDesignPattern.Observer.NotificationAlertObserver;

public class Main {
    public static void main(String[] args) {
        StockObserverAble stockObserverAble = new IphoneObserverAbleImpl( );

        NotificationAlertObserver observer1 = new EmailNotificationObserver(stockObserverAble, "tinkuv047@gmail.com");
        NotificationAlertObserver observer2 = new EmailNotificationObserver(stockObserverAble, "tinkuverma@gmail.com");
        NotificationAlertObserver observer3 = new EmailNotificationObserver(stockObserverAble, "9521386314");
        stockObserverAble.add(observer1);
        stockObserverAble.add(observer2);
        stockObserverAble.add(observer3);
        stockObserverAble.setCount(18);

    }
}
