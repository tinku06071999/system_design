package DesignPatterns.ObserverDesignPattern.Observer;

import DesignPatterns.ObserverDesignPattern.ObserveAble.StockObserverAble;

public class EmailNotificationObserver implements NotificationAlertObserver {
    String emailId;
    private final StockObserverAble stockObserverAble;

    public EmailNotificationObserver(StockObserverAble stockObserverAble, String emailId){
        this.stockObserverAble = stockObserverAble;
        this.emailId = emailId;
    }
    @Override
    public void update(){
        sendEmail(emailId, "Prodduct is in stock, Hurry up!");
    }
    public void sendEmail(String emailId, String msg){
        System.out.println("Email sent to: " + emailId);
    }
}
