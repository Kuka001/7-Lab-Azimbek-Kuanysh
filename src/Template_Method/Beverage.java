package Template_Method;

public abstract class Beverage {
    public final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        addCondiments();
    }

    private void boilWater() {
        System.out.println("Кипячение воды...");
    }

    protected abstract void brew();

    private void pourInCup() {
        System.out.println("Наливание в чашку...");
    }

    protected abstract void addCondiments();
}