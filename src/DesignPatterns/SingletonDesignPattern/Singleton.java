package DesignPatterns.SingletonDesignPattern;

import java.util.concurrent.locks.Lock;

public class Singleton {
    private static Singleton instance = null;

    private Singleton(){
        System.out.println("Constructor called. New Instance created");
    }
    // for now this is not thread safe because lets suppose we have two threads t1 and t2 when they called
    // intially they both can check for instance whether it is null or not and they find it null intially and
    // both can enter in if statement and create the two objects of singleton;
    // to solve this issue we use locks, basically when one thread enters in if statment then it will lock it
    public static Singleton getInstance(){
        if(instance == null){
            return instance = new Singleton();
        }
        return instance;
    }
}
