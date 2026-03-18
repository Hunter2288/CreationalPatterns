package AbstractFactory;

public class FactoryCoffee extends SpeciesFactory{
    @Override
    public CoffeeAb getCoffeeAb(String type){
        if("Americano".equals(type)){
            return new Americano();
        }else{
            return new Espresso();
        }
    }
}
