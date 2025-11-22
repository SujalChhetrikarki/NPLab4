import java.util.Scanner;

class AverageCalculator {
    private double[] numbers;

    public AverageCalculator(double[] numbers) {
        this.numbers = numbers;
    }

    public double findAverage() {
        double sum = 0;
        for (double n : numbers) {
            sum += n;
        }
        return sum / numbers.length;
    }
}

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many numbers? ");
        int n = sc.nextInt();

        double[] arr = new double[n];
        System.out.println("Enter the numbers:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextDouble();
        }

        AverageCalculator avg = new AverageCalculator(arr);
        double result = avg.findAverage();

        System.out.println("Average = " + result);
    }
}
