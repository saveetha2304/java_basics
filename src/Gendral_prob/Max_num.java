package Gendral_prob;
import java.util.*;

public class Max_num {
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        int num=sc.nextInt();
        int max=0;
        while(num>0){
            int remainder=num%10;
            if(remainder>max){
                max=remainder;


            }
            num=num/10;

        }
        System.out.println(max);
    }
}
