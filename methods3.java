//Write a method that accepts two integers and returns the power of the first number raised to the second number.
import java.util.Scanner;
public class methods3 {
    static float power(float x,float y){
        float result=x;
        if (y==0 ){
            System.out.println("Anything to the power 0 is always 1");
             result =1;
            return result;
        }
        else {
            float base = x;
            
            for (float i=y;i>=2;i--){
                result = result *base;
              
            }
              System.out.println("the result of "+x+"to the power "+y+ " is "+result);
                
            return result;
        
        }

    }
    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter the number ");
         int num=sc.nextInt();
         System.out.println("Enter the power ");
         int power = sc.nextInt();
         float c=power(num,power);
    }

}
