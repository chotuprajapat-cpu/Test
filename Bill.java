import java.util.*;
public class Bill{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter pencil Amount :");
        float a = s.nextFloat();
        System.out.println("Enter pen amount: ");
        float b = s.nextFloat();
        System.out.println("Enter eraser amount : ");
        float c =s.nextFloat();
         
        float d = (a + b + c);

        System.out.println("Original amount : " + d);

       double e = d + (d * 0.18);

        System.out.println("Amount with 18% GST : " + e);





    }
} 