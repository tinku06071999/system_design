package DesignPatterns.SingletonDesignPattern;

// this class is designed to ake the Singleton class thread safe
// The idea is using locks on critical section(i.e. the if statement where the instance is creating)
//basically when one thread enters in if statement then it will lock it
//In java we use synchronized section to make the class thread safe
//before that we also have to use volatile keyword with our instance variable
//Think of object creation in Java (new Singleton()) like building and moving into a new house.When you
// write instance = new Singleton();, you see it as one single step. But the computer actually breaks it
// down into three smaller steps:
// Step A: Reserve the plot of land (Allocate memory).
// Step B: Build the house, install plumbing, and paint the walls(Run the constructor to initialize the object).
// Step C: Hand over the keys and publish the address so people can visit (Assign the memory address to the
// instance variable).
// The Problem: Out-of-Order Execution (No volatile)To make things run faster,
// the Java compiler or your phone/computer CPU is allowed to reorder these steps if it thinks
// it won't change the outcome. It might change the order to: Step A ----->  Step C ------> Step B.Here is
// exactly how that breaks in a multi-threaded app:Thread 1 enters the synchronized block. It reserves
// the memory (Step A) and hands over the keys/publishes the address (Step C). Crucially, it hasn't
// actually built the house yet (Step B is delayed).Thread 2 arrives at the exact same millisecond.
// It checks if (instance == null).Because Thread 1 already did Step C, instance is not null. Thread 2
// thinks, "Awesome, the house is ready!" and immediately takes the keys.Thread 2 tries to walk inside
// and turn on the lights (instance.doSomething()). But because Thread 1 hasn't actually finished building
// it (Step B), the house has no walls or electricity. Boom! The app crashes (usually a
// NullPointerException or corrupted data).
// The Solution: What volatile Actually DoesWhen you add volatile
// to your variable: private static volatile Singleton instance = null;
//It puts up a strict stop sign (a memory barrier). It forces the computer to follow the exact
// order: A -----> B -----> C.It tells Thread 1: “You are absolutely forbidden from handing over
// the keys (Step C) until every single brick is laid and the paint is dry (Step B).”Because of this,
// Thread 2 will only ever see instance as non-null after it is 100% fully built and safe to use.

import javax.swing.*;

public class SingletonThreadSafe {
  private static volatile SingletonThreadSafe instance = null;

  private SingletonThreadSafe (){
      System.out.println("Instance is created");
  }
  public SingletonThreadSafe getInstance(){
      if(instance == null){
          synchronized (SingletonThreadSafe.class){
              if(instance == null){
                 instance = new SingletonThreadSafe();
              }
          }
      }
      return instance;
  }
}
// why we need double chek for instance
// Think of the double-null check like a security guard at a popular VIP club.If the club had only one
// check inside the locked room, or only one check outside, it would cause major problems. We check twice
// to get the perfect balance of speed and safety.Here is why we need both checks:
// 1. The First Check (Outside the Gate) — For SpeedWhy it's there: To prevent a massive traffic jam.How
// it works: Once the Singleton object is created, it stays created forever. If we locked the door every
// single time a thread wanted to access it, your app would slow down to a crawl.The result:
// The first check lets 99% of future requests pass right through instantly without waiting in line for a lock.
// 2. The Lock (The VIP Gate)When two threads arrive at the exact same millisecond at the very beginning
// when the object is still null, they both pass the first check. They both want to build the object.
// The lock ensures only one thread can enter the building room at a time.
// 3. The Second Check (Inside the Gate) — For SafetyWhy it's there: To prevent a duplicate object
// from being created. How it works: Imagine Thread A and Thread B both pass the first check because
// the object is null.Thread A gets the lock first, steps inside, and creates the object. Then it
// leaves and releases the lock.Now, Thread B is waiting right at the gate. It finally enters.
// If there wasn't a second check, Thread B would blindly create a second instance of your Singleton,
// completely ruining the pattern.The second check forces Thread B to look at the table and
// realize,"Oh wait, Thread A just built it while I was waiting in line. I'll just use that one."
// Summary:
// Check 1 keeps things fast so you don't lock unnecessarily.
// Check 2 keeps things safe so you don't accidentally create duplicates when multiple threads arrive at
// the same time.
