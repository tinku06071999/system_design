package DesignPatterns.FactoryDesignPattern.FactoryMethod;


public class PremiumWheatBurger implements BurgerKing {
    @Override
    public void prepare(){
        System.out.println("Preparing Premium Wheat Burger...");
    }
}
