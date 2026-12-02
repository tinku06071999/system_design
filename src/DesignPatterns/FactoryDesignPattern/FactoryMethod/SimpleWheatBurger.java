package DesignPatterns.FactoryDesignPattern.FactoryMethod;

public class SimpleWheatBurger implements BurgerKing {

    @Override
    public void prepare(){
        System.out.println("Preparing Simple Wheat Burger");
    }
}
