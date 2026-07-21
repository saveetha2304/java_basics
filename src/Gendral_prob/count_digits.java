package Gendral_prob;
import java.util.*;

public class count_digits {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int number=sc.nextInt();
        int count=0;
        while (number>0){
            int remainder=number%10;
            if(remainder < 0){
                System.out.println("-1");
            }
            count ++;
            number=number/10;
        }
        System.out.println(count);
    }
}
