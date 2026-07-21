package Gendral_prob;
import java.util.*;

public class odd_count_even {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a num");
        int num=sc.nextInt();
        int count1=0;
        int count2=0;
        while(num>0){
            int rem=num%10;
            if(rem%2==0){
                count1 ++;

                System.out.println("even");
            }
            else if(rem%2!=0){
                count2 ++;

                System.out.println("odd");
            }
            num=num/10;

        }
        System.out.println(count1);
        System.out.println(count2);

    }
}
