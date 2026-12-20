package animals;

import food.Food;
import food.Meat;

public abstract class Carnivorous extends Animal {
    @Override
    public void eat(Food food) {
        if (food instanceof Meat) {
            satiety += food.getEnergy();
            System.out.println("Хищник поел мяса. Сытость: " + satiety);
        } else {
            System.out.println("Хищник не ест траву!");
        }
    }
}