package Gendral_prob;
import java.util.*;

public class bank_attempts {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int total_am = sc.nextInt();
        int want_amt = sc.nextInt();
        System.out.println("total_am:");
        System.out.println("want_amt:");
        System.out.println("ATTEMPT; Enter withdraw amount:");
        if(total_am<= want_amt){
            System.out.println("Insufficient");
        }
        else if(total_am >= want_amt){
            System.out.println("sufficient");
            System.out.println(total_am-want_amt);
            System.out.println("Thank you!!");

        }
    }
}
