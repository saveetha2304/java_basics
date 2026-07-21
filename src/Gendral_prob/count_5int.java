package Gendral_prob;
import java.util.*;

public class count_5int {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a values");
        int value=sc.nextInt();
        int count=0;
        while(value>0){
            int remainder=value%10;
            if(remainder==5){
                count ++;

            }
            value=value/10;
        }
        System.out.println(count);
    }
}
