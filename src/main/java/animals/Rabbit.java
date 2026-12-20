package animals;

public class Rabbit extends Herbivore implements Run, Voice {
    @Override
    public void run() {
        System.out.println("Кролик бегает");
    }

    @Override
    public String getVoice() {
        return "Пи-пи";
    }
}