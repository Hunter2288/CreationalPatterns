package AbstractFactory;

public class AbstractFactory{
    public SpeciesFactory getSpeciesFactory(String type){
        if("Milk".equals(type)){
            return new FactoryCoffeeMilk();
        }else {
            return new FactoryCoffee();
        }
    }
}
