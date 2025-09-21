public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();

        double weightKilo = 56.5;
        double heightMetre = 1.71;

        int index = service.calculate(weightKilo, heightMetre);

        System.out.println(index);
    }
}