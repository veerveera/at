package animals;

import food.Food;
import food.Meat;

public abstract class Carnivorous extends Animal {
    @Override
    public void eat(Food food) {
        if (food instanceof Meat) {
            increaseSatiety(food.getEnergy());
            System.out.println(getClass().getSimpleName() + " ест мясо. Сытость: " + getSatiety());
        } else {
            System.out.println(getClass().getSimpleName() + " не ест траву, это хищник!");
        }
    }
}