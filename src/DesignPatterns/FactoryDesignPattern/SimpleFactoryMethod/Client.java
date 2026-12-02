package DesignPatterns.FactoryDesignPattern.SimpleFactoryMethod;

public class Client {
    public static void main(String[] args) {
        String type = "Simple";
        BurgerFactory bf = new BurgerFactory();
        BurgerKing bgk = bf.create(type);
        bgk.prepare();
    }
}
