package animals;

import food.Food;

public abstract class Animal {
    private int satiety;

    public int getSatiety() {
        return satiety;
    }

    protected void increaseSatiety(int energy) {
        this.satiety += energy;
    }

    public abstract void eat(Food food);
}