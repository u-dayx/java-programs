import java.util.Scanner;
public class palindrome {
    static String check(String word){
       

        int i = 0; 
        int j= word.length()-1;
        String WORD = word.toLowerCase();
        while(i<j){
            if(WORD.charAt(i)!=WORD.charAt(j)){
                System.out.println("The entered string is not palindrome ");
                System.exit(0);
                
            }
            
            
              i++;
        j--;


        }
        System.out.println("The given string is palindrome ");
    
      return WORD;

    }
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Try to enter a palindrome string ");
        String W = sc.nextLine();
        String word = check(W);
    }

    
}
