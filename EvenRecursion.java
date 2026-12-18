import java.util.Scanner;

public class EvenRecursion {

    static int sumEven(int n) {

        if (n <= 0) {
            return 0;
        }

        if (n % 2 == 0) {
            return n + sumEven(n - 1);
        }

        return sumEven(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int result = sumEven(n);

        System.out.println("Sum of even numbers: " + result);
    }
}

