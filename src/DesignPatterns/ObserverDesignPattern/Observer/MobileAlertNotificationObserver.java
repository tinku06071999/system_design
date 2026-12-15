package DesignPatterns.ObserverDesignPattern.Observer;

import DesignPatterns.ObserverDesignPattern.ObserveAble.StockObserverAble;

public class MobileAlertNotificationObserver implements NotificationAlertObserver {
    private final StockObserverAble stockObserverAble;
    String mobileNo;

    public MobileAlertNotificationObserver(StockObserverAble stockObserverAble, String mobileNo){
        this.stockObserverAble = stockObserverAble;
        this.mobileNo = mobileNo;
    }
    @Override
    public void update(){
        sendUpdate(mobileNo, " Iphone is in stocj. Hurry Up");
    }
    public void sendUpdate(String mobileNo, String msg){
        System.out.println("msg sent to " + mobileNo);
    }
}

