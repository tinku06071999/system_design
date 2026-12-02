package DesignPatterns.FactoryDesignPattern.FactoryMethod;


public class StandardWheatBurger implements BurgerKing{

    @Override
    public void prepare(){
        System.out.println("Preparing Standard Wheat Burger...");
    }
}
