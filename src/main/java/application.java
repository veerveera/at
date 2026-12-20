import animals.Kotik;

public class application {
    public static void main(String[] args) {
        Kotik first = new Kotik("Рыжик", "мяу", 5, 4.2);

        Kotik second = new Kotik();
        second.setName("Кокос");
        second.setVoice("мяу");
        second.setSatiety(3);
        second.setWeight(3.8);

        String[] day = first.liveAnotherDay();
        for (String line : day) {
            System.out.println(line);
        }

        System.out.println("Имя: " + first.getName() + ", вес: " + first.getWeight());
        System.out.println("Одинаково разговаривают: " + compareVoice(first, second));
        System.out.println("Количество котиков: " + Kotik.getCount());
    }

    public static boolean compareVoice(Kotik first, Kotik second) {
        if (first == null || second == null) {
            return false;
        }

        if (first.getVoice() == null) {
            return second.getVoice() == null;
        }

        return first.getVoice().equals(second.getVoice());
    }
}