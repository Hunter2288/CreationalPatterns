package Builder;

public class MainBuilder {
    public static void main(String[] args) {
        Coffee coffee = new CoffeeBuilder().addMilk().addSugar().build();
        System.out.println(coffee.showCoffee());
    }
}