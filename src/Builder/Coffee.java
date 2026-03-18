package Builder;

public class Coffee {
    private boolean milk;
    private boolean sugar;
    private boolean syrup;

    public void setMilk(boolean milk) {
        this.milk = milk;
    }

    public void setSugar(boolean sugar) {
        this.sugar = sugar;
    }

    public void setSyrup(boolean syrup) {
        this.syrup = syrup;
    }

    public String showCoffee() {
        return "Coffee with: " + (milk ? "milk " : "") + (sugar ? "sugar " : "") + (syrup ? "syrup " : "");
    }
}