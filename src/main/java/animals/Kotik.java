package animals;

public class Kotik {
    private String name;
    private String voice;
    private int satiety;
    private double weight;
    private static int count = 0;
    private static final int METHODS = 5;

    public Kotik(String name, String voice, int satiety, double weight) {
        this.name = name;
        this.voice = voice;
        this.satiety = satiety;
        this.weight = weight;
        count++;
    }

    public Kotik() {
        this("Без имени", "мяу", 0, 0.0);
    }

    public String getName() {
        return name;
    }

    public String getVoice() {
        return voice;
    }

    public int getSatiety() {
        return satiety;
    }

    public double getWeight() {
        return weight;
    }

    public static int getCount() {
        return count;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setVoice(String voice) {
        this.voice = voice;
    }

    public void setSatiety(int satiety) {
        this.satiety = satiety;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public boolean play() {
        return performAction("играл");
    }

    public boolean sleep() {
        return performAction("спал");
    }

    public boolean wash() {
        return performAction("умывался");
    }

    public boolean walk() {
        return performAction("гулял");
    }

    public boolean hunt() {
        return performAction("охотился");
    }

    private boolean performAction(String action) {
        if (satiety > 0) {
            satiety--;
            System.out.println(name + " " + action);
            return true;
        }

        System.out.println(name + " просит есть");
        return false;
    }

    public void eat(int units) {
        eat(units, "корм");
    }

    public void eat(int units, String food) {
        satiety += units;
        System.out.println(name + " ест " + food);
    }

    public void eat() {
        eat(1, "корм");
    }

    public String[] liveAnotherDay() {
        String[] day = new String[24];

        for (int hour = 0; hour < 24; hour++) {
            int action = (int) (Math.random() * METHODS) + 1;
            String description;
            boolean completed;

            switch (action) {
                case 1:
                    completed = play();
                    description = "играл";
                    break;
                case 2:
                    completed = sleep();
                    description = "спал";
                    break;
                case 3:
                    completed = wash();
                    description = "умывался";
                    break;
                case 4:
                    completed = walk();
                    description = "гулял";
                    break;
                case 5:
                    completed = hunt();
                    description = "охотился";
                    break;
                default:
                    completed = false;
                    description = "ничего не делал";
            }

            if (!completed) {
                eat(1, "корм");
                description = "ел";
            }

            day[hour] = hour + " - " + description;
        }

        return day;
    }
}