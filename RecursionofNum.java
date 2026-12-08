import java.util.Scanner;
public class RecursionofNum {
    static  void Numbers(int x){
        if(x==0){
            System.out.println("0");
            System.exit(0);
            
        }
        else{
            System.out.println(x);
            Numbers(x-1);
        }
    }
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        Numbers(n);


    }
    
}
