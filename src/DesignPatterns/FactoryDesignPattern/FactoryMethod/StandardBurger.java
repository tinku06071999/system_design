package DesignPatterns.FactoryDesignPattern.FactoryMethod;


public class StandardBurger implements BurgerKing{

    @Override
    public void prepare(){
        System.out.println("Preparing Standard burger...");
    }
}
