package example;
import java.util.*;

public class Atm_pro {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("withdraw amount");
        System.out.println("amount");
        int wd_a=sc.nextInt();
        int am=sc.nextInt();
        if(wd_a%100==0&&am>=500){
            int afterwd_a=am-wd_a;
            System.out.println(afterwd_a);
            System.out.println("success");
        }
        else{
            System.out.println("failed");
        }
    }
}
