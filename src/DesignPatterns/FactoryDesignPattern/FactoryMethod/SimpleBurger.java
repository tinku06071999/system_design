package DesignPatterns.FactoryDesignPattern.FactoryMethod;


public class SimpleBurger implements BurgerKing {

    @Override
    public void prepare(){
        System.out.println("Preparing Simple Burger...");
    }
}
