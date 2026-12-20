package animals;

public class Horse extends Herbivore implements Run, Swim, Voice {
    @Override
    public void run() {
        System.out.println("Лошадь бегает");
    }

    @Override
    public void swim() {
        System.out.println("Лошадь плавает");
    }

    @Override
    public String getVoice() {
        return "Иго-го";
    }
}