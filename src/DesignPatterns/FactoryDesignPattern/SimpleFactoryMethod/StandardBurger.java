package DesignPatterns.FactoryDesignPattern.SimpleFactoryMethod;

public class StandardBurger implements BurgerKing{
    @Override
    public void prepare(){
        System.out.println("Preparing the Standard burger...");
    }
}
