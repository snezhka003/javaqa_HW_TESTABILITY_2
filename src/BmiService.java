public class BmiService {
    public int calculate(double weightKilo, double heightMetre) {

        int index = (int) (weightKilo / Math.pow(heightMetre, 2));

        return index;
    }
}
