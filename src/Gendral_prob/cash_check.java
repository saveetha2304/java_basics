package Gendral_prob;
import java.util.*;

public class cash_check {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a alphabet:");
        char ch=sc.nextLine().charAt(0);
        if(ch>='a' && ch<='z'){
            System.out.println("small letters");
            System.out.println(ch-0);
        }
        else if (ch>='A' && ch<='Z'){
            System.out.println("capital letters");
        }
        else{
            System.out.println("Invalid");
        }
    }

}
