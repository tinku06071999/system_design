package DesignPatterns.FactoryDesignPattern.SimpleFactoryMethod;

public class SimpleBurger implements BurgerKing {

    @Override
    public void prepare(){
        System.out.println("Preparing the Simple burger....");
    }
}
