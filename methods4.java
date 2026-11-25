import java.util.Scanner;

public class methods4 {
    static float degree(float c) {
        float fahrenheit;
        if (c == 0) {
            System.out.println("Celsius is zero");
            return 32f;
        } else if (c == 25) {
            fahrenheit = (c * (9 / 5f)) + 32;
            System.out.println("The degree celsius is 25");
            return fahrenheit;
        } else if (c == -40) {
            fahrenheit = (c * (9 / 5f)) + 32;
            System.out.println("The degree celsius is -40");
            return fahrenheit;
        } else {
            fahrenheit = (c * (9 / 5f)) + 32;
            System.out.println("The degree celsius is " + c);
            return fahrenheit;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temperature in Celsius: ");
        float c = sc.nextFloat();
        float value = degree(c);
        System.out.println("The value of the fahrenheit is " + value);
        sc.close();
    }
}