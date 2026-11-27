import java.util.Scanner;
public class MethodOverloading {
    static float Method(float x){
        float areaCIR;
        float pi = 3.14f;
       areaCIR=pi*(x*x);
       System.out.println("Area of circle is "+areaCIR);
       return areaCIR;
    }
    static float Method(float x,float y){
        float areaREC;
        areaREC=x*y;
        System.out.println("Area of rectangle is "+areaREC);
        return areaREC;

    }
    static int Method(int x ){
        int areaSQR;
        areaSQR=(x*x);
        System.out.println("Area of square is "+areaSQR);
        return areaSQR;
    }
    public static void main (String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter radius of the circle");
        float a = sc.nextFloat();
        System.out.println("Enter the length of rectangle");
        float b = sc.nextFloat();
        System.out.println("Enter the breadth  of rectangle");
        float c= sc.nextFloat();
        System.out.println("Enter the side of a square");
        int  d = sc.nextInt();
        float aa = Method(a);
        float bc = Method(b,c);
        int cc = Method(d);
        

    }
}
