package Singleton;

import java.util.Scanner;

public class CoffeeShopManager {
    private static CoffeeShopManager coffeeShopManager = null;
    private CoffeeShopManager(){
    }

    public static CoffeeShopManager getInstance(){
        if(coffeeShopManager == null){
            coffeeShopManager = new CoffeeShopManager();
        }
        return coffeeShopManager;
    }
    public void createCoffee(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Wish type of coffee you want to order? : ");
        String str = scanner.nextLine();
        System.out.println("Make " + str);
    }
}
