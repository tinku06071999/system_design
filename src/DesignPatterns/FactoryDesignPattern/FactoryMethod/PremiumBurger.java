package DesignPatterns.FactoryDesignPattern.FactoryMethod;


public class PremiumBurger implements BurgerKing {
    @Override
    public void prepare(){
        System.out.println("Preparing Premium Burger...");
    }
}
