import java.util.Scanner;
public class MethodOverloading1 {
    static String Greetings(String x){
     System.out.println(" Hello "+x);
     return x;
    }
    static char Greetings(char y){
        System.out.println(" Hey "+y);
        return y;
    }
    static void Greetings(){
        System.out.println("Welcome");
        
    }
    public static void main (String []args){
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the first name of a guest");
       String first = sc.nextLine();
       System.out.println("Enter the  last name of a guest");
       char last = sc.next().charAt(0);
       Greetings(first);
       Greetings(last);
       Greetings();

       
    }

    
    
}
