import java.util.Scanner;
public class RecursionExponent {
    static  int Pow(int x,int y){
        int value=1;
        if(y==0){
            return 1;
        }
        else if(y<0){
            throw new IllegalArgumentException("Exponent must be non negatiive for intger return ");
        }
        return x*Pow(x, y-1);
        }

        
         public static void main(String[]args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the value of a number :");
            int a = sc.nextInt();
            System.out.println("Enter the value of the exponent or power : ");
            int b = sc.nextInt();
             int c =Pow(a,b);
             System.out.println("The value of "+a+"power "+b+" is "+c);

}
}
    

