package Gendral_prob;
import java.util.*;

public class greatest_commondivisor {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a first number:");
        System.out.println("Enter a second number:");
        int num1=sc.nextInt();
        int num2=sc.nextInt();
        while(num2>0){
            int next=num1%num2;
            num1=num2;
            num2=next;
        }
        System.out.println(num1);
    }
}
