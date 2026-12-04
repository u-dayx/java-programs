import java.util.Scanner;
public class digitCounter {
    static int Counter(int x){
        int digits=0;
        if(x==0){
        
            return 1;
        }
        long num = (int)Math.abs(x);
        while(num>0){
            num=num/10;
            digits++;
        }
        return digits;   
}
public static void main (String []args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter an integer ");
    int number = sc.nextInt();
    int c = Counter(number);
    System.out.println("The total number of digits in your entered integer is "+ c);
}
}