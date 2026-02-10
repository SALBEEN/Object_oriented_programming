package pdf1;

class SeriesCalculator {
    public static int calculateSum(int n) {
        int a = 1;
        int d = 2;
        int sum = (n / 2) * (2 * a + (n - 1) * d);
        return sum;
    }
}

public class SeriesDemo {
    public static void main(String[] args) {
        System.out.println("Sum of first 5 odd numbers: " + SeriesCalculator.calculateSum(5));
        System.out.println("Sum of first 10 odd numbers: " + SeriesCalculator.calculateSum(10));
        System.out.println("Sum of first 1 odd number: " + SeriesCalculator.calculateSum(1));
    }
}
