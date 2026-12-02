package DesignPatterns.FactoryDesignPattern.SimpleFactoryMethod;

public class PremiumBurger implements BurgerKing {
    @Override
    public void prepare(){
        System.out.println("Preparing the premium burger");
    }
}
