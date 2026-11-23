public class methods {
  static int largest (int a, int b,int c){
    if(a>b && a>c){
        System.out.println(" a is the greatest");
        return a;
    }
    else if(b>a &&b>c){
        System.out.println("b is the greatest ");
        return b;
    }
    else{
        System.out.println("c is the greatest ");
        return c;
    }
    
  }
  public static void main (String[]args){
    int a =99;
    int c=864;
    int b= 32;
   int num = largest(a,b,c);
    System.out.println("the greatest among 3 numbers is :"+ num );
  }
    
}
