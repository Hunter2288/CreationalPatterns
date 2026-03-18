package Prototype;

public class MainPrototype {

    public static void main(String[] args) {

        Coffee coffee1 = new Coffee("Latte");
        System.out.println("Original: " + coffee1);

        Coffee coffee2 = (Coffee) coffee1.doClone();
        System.out.println("Clone: " + coffee2);
    }
}