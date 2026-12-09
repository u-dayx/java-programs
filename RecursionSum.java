public class RecursionSum {
    static int add(int x){
        int sum=0;
        if(x==0){
            return 0;
        }
        else{
            sum=x+add(x-1);
        }
        return sum;

    }
    public static void main(String[]args){
        
        System.out.println("The sum from number n to 1 is "+add(22));
    }
    
}
