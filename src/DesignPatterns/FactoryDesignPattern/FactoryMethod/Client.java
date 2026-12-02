package DesignPatterns.FactoryDesignPattern.FactoryMethod;

public class Client {
    public static void main(String[] args) {
        String type = "SimpleWheatBurger";
        BurgerFactory bgf = new VermaBurger();
        BurgerKing bgk = bgf.create(type);
        bgk.prepare();
    }
}
