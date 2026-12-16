import java.util.Scanner;
public class SumOfDigitsRecursion {
    static int Sum(int x){
        int c;
        if(x<0){
            throw new IllegalArgumentException("Number cannot be less than zero ");
        
        }
        else if(x==0){
            return 0;
        }
        
         c=x%10;
        
        return c+Sum(x/10);

    }
    public static void main(String []args){
        System.out.println("Enter the value of the sum");
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt();
        int sum = Sum(s);
        System.out.println("The sum of value of entered number is : "+sum);

    }
}
