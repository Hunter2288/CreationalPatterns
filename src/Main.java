import AbstractFactory.AbstractFactory;
import Factory.Coffee;
import Factory.FactoryCoffee;
import Singleton.CoffeeShopManager;
import AbstractFactory.SpeciesFactory;
import AbstractFactory.CoffeeAb;

void main() {
    int n;
    Scanner scanner = new Scanner(System.in);
    while (true){
        System.out.println("Enter wish patern you want to use:");
        System.out.println("1.Singleton \n" + "2.Factory \n" + "3.AbstractFactory \n" +"9.End");

        n = scanner.nextInt();
        scanner.nextLine();
        if(n == 9){
            break;
        }
        switch (n){
            case 1:
                System.out.println("----------Singleton----------");
                CoffeeShopManager coffeeShopManager = CoffeeShopManager.getInstance();
                coffeeShopManager.createCoffee();
                break;
            case 2:
                System.out.println("----------Factory----------");
                FactoryCoffee factoryCoffee = new FactoryCoffee();
                System.out.println("What kind of coffee do you want?");
                String type = scanner.nextLine();
                Coffee a = factoryCoffee.getCoffee(type);
                System.out.println(a.MakeCoffee());
                break;
            case 3:
                System.out.println("----------AbstractFactory----------");
                AbstractFactory abstractFactory = new AbstractFactory();
                SpeciesFactory speciesFactory1 = abstractFactory.getSpeciesFactory("Milk");
                CoffeeAb a1 = speciesFactory1.getCoffeeAb("Latte");
                System.out.println(a1.MakeCoffee());
                SpeciesFactory speciesFactory2 = abstractFactory.getSpeciesFactory("NoMilk");
                CoffeeAb a2 = speciesFactory2.getCoffeeAb("Americano");
                System.out.println(a2.MakeCoffee());
                System.out.println();
                break;

            default:
                    System.out.println("Incorrect meaning");
                break;
        }
    }
}
