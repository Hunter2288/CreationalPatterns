package Factory;

public class FactoryCoffee {
    public Coffee getCoffee(String type){
        if("Espresso".equals(type)){
            return new Espresso();
        } else if ("Cappuccino".equals(type)) {
            return new Cappuccino();
        }else {
            return new Latte();
        }
    }
}
