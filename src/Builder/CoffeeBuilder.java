package Builder;

public class CoffeeBuilder {
    private Coffee coffee;

    public CoffeeBuilder() {
        coffee = new Coffee();
    }

    public CoffeeBuilder addMilk() {
        coffee.setMilk(true);
        return this;
    }

    public CoffeeBuilder addSugar() {
        coffee.setSugar(true);
        return this;
    }

    public CoffeeBuilder addSyrup() {
        coffee.setSyrup(true);
        return this;
    }

    public Coffee build() {
        return coffee;
    }
}
