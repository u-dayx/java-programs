public class p77 {
    static void change(int []arr){
        arr[0]=98;
    }
    public static void main (String[]args){
        int [] marks = {67,73,78,43,5,6,3};
        change(marks);
        System.out.println(marks[1]);
    }
    
}
