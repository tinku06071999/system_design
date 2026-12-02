package DesignPatterns.FactoryDesignPattern.SimpleFactoryMethod;

 public class BurgerFactory {
     String type;
     public BurgerKing create (String type) {
         if (type.equals("Simple")) {
            return new SimpleBurger();
         }else if(type.equals("Standard")){
            return new StandardBurger();
         }else if(type.equals("Premium")){
            return new PremiumBurger();
         }else{
             System.out.println("Invalid Burger Type!");
            return null;
         }
     }

}
