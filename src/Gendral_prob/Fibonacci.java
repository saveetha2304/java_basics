package Gendral_prob;
import java.util.*;

public class Fibonacci {
    public static void main(String[]args)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter no of fibonacci");
        int num=sc.nextInt();
        int first=0;
        int second=1;




        if (num>=2){
            System.out.println("0");
        }
        else if (num>=1){
            System.out.println("1");
        }

        for (int i=3;i<=num;i++) {
             int next = first + second;
             first = second;
             second = next;
            System.out.println(next);

        }




    }
}
