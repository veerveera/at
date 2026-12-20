package animals;

import food.Food;
import food.Grass;

public abstract class Herbivore extends Animal {
    @Override
    public void eat(Food food) {
        if (food instanceof Grass) {
            increaseSatiety(food.getEnergy());
            System.out.println(getClass().getSimpleName() + " ест траву. Сытость: " + getSatiety());
        } else {
            System.out.println(getClass().getSimpleName() + " не ест мясо, это травоядное!");
        }
    }
}