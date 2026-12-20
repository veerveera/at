package animals;

public class Duck extends Herbivore implements Run, Swim, Fly, Voice {
    @Override
    public void run() {
        System.out.println("Утка бегает");
    }

    @Override
    public void swim() {
        System.out.println("Утка плавает");
    }

    @Override
    public void fly() {
        System.out.println("Утка летает");
    }

    @Override
    public String getVoice() {
        return "Кря-кря";
    }
}