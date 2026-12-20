package animals;

public class Kotik extends Carnivorous implements Run, Swim, Voice {
    @Override
    public void run() {
        System.out.println("Котик бегает");
    }

    @Override
    public void swim() {
        System.out.println("Котик плавает");
    }

    @Override
    public String getVoice() {
        return "Мяу";
    }
}