package pdf1;

// SimplePalindrome.java - Place in src/

import java.util.Scanner;

public class CheckPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.nextLine();
        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }

        if (str.equalsIgnoreCase(rev)) {
            System.out.println("String is PALINDROME");
        } else {
            System.out.println("String is NOT palindrome");
        }

        // Number Palindrome

        System.out.print("Enter number: ");
        int num = sc.nextInt();
        int original = num;
        int reverse = 0;

        while (num > 0) {
            reverse = reverse * 10 + (num % 10);
            num = num / 10;
        }

        if (original == reverse) {
            System.out.println("Number is PALINDROME");
        } else {
            System.out.println("Number is NOT palindrome");
        }

        sc.close();
    }
}
