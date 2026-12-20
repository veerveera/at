import animals.Duck;
import animals.Fish;
import animals.Horse;
import animals.Kotik;
import animals.Rabbit;
import animals.Swim;
import animals.Wolf;
import employee.Worker;
import food.Grass;
import food.Meat;

public class Zoo {
    public static void main(String[] args) {
        Duck duck = new Duck();
        Rabbit rabbit = new Rabbit();
        Horse horse = new Horse();
        Kotik kotik = new Kotik();
        Fish fish = new Fish();
        Wolf wolf = new Wolf();

        Grass grass = new Grass();
        Meat meat = new Meat();

        Worker worker = new Worker();

        worker.feed(duck, grass);
        worker.feed(duck, meat);
        worker.feed(rabbit, grass);
        worker.feed(horse, meat);
        worker.feed(kotik, meat);
        worker.feed(kotik, grass);
        worker.feed(fish, meat);
        worker.feed(wolf, grass);

        worker.getVoice(duck);
        worker.getVoice(rabbit);
        worker.getVoice(horse);
        worker.getVoice(kotik);
        worker.getVoice(wolf);

        Swim[] pond = createPond();
        for (Swim swimmer : pond) {
            swimmer.swim();
        }
    }

    public static Swim[] createPond() {
        return new Swim[] {
                new Duck(),
                new Duck(),
                new Fish(),
                new Kotik(),
                new Horse(),
                new Wolf()
        };
    }
}