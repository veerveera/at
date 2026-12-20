package animals;

public class Wolf extends Carnivorous implements Run, Swim, Voice {
    @Override
    public void run() {
        System.out.println("Волк бегает");
    }

    @Override
    public void swim() {
        System.out.println("Волк плавает");
    }

    @Override
    public String getVoice() {
        return "Ау-у-у";
    }
}