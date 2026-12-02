package DesignPatterns.FactoryDesignPattern.FactoryMethod;


public class VermaBurger implements BurgerFactory{
    @Override
    public BurgerKing create(String type){
        if(type.equals("PremiumWheatBurger")){
            return new PremiumWheatBurger();
        }else if(type.equals("StandardWheatBurger")){
            return new StandardWheatBurger();
        }else if(type.equals("SimpleWheatBurger")){
            return new SimpleWheatBurger();
        }else{
            System.out.println("Invalid Burger type");
            return null;
        }
    }
}
