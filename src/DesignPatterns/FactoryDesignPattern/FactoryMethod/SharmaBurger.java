package DesignPatterns.FactoryDesignPattern.FactoryMethod;

public class SharmaBurger implements BurgerFactory{
    @Override
    public BurgerKing create(String type){
        if(type.equals("PremiumBurger")){
            return new PremiumBurger();
        }else if(type.equals("StandardBurger")){
            return new StandardBurger();
        }else if(type.equals("SimpleBurger")){
            return new SimpleBurger();
        }else{
            System.out.println("Invalid Burger type");
            return null;
        }
    }
}
