package pdf1;

import java.util.Scanner;

class NegativeException extends Exception {
    public NegativeException(String message) {
        super(message);
    }
}

public class NegativeNumberCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        for (int i = 0; i < n; i++) {
            try {
                System.out.print("Enter number " + (i + 1) + ": ");
                numbers[i] = sc.nextInt();

                if (numbers[i] < 0) {
                    throw new NegativeException("NegativeException: Negative numbers not allowed!");
                }
            } catch (NegativeException e) {
                System.out.println(e.getMessage());
                i--;
            } catch (Exception e) {
                System.out.println("Invalid input!");
                i--;
                sc.next();
            }
        }

        System.out.println("\nValid numbers entered:");
        for (int num : numbers) {
            if (num >= 0) {
                System.out.print(num + " ");
            }
        }
        sc.close();
    }
}
