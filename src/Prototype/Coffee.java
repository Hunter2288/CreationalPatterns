package Prototype;

public class Coffee implements Prototype{
    private String type;

    public Coffee(String type) {
        this.type = type;
    }

    @Override
    public Prototype doClone() {
        return new Coffee(type);
    }

    @Override
    public String toString() {
        return "Coffee: " + type;
    }
}
