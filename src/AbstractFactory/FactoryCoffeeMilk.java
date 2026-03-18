    package AbstractFactory;

    public class FactoryCoffeeMilk extends SpeciesFactory{

        @Override
        public CoffeeAb getCoffeeAb(String type){
            if("Latte".equals(type)){
                return new Latte();
            }else{
                return new Cappuccino();
            }
        }
    }
