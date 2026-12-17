import java.util.Scanner;
public class RecursionString {
    static String Reverse(String word){
        if(word==null){
            return null;
        }
        if(word.length()<=1){
            return word;
        }
        return Reverse(word.substring(1))+ word.charAt(0);
    }
     public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string to be reversed ");
        String s = sc.nextLine();
        String W=Reverse(s);
        System.out.println("The reversed String is "+W);
    }
    
}
