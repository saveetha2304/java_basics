package Gendral_prob;
import java.util.*;

public class Area_circle {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter radius:");
        int radius=sc.nextInt();
        double circle=0;


         if(radius >=0){
             circle=3.14*radius*radius;
             System.out.println(circle);

         }
    }
}
