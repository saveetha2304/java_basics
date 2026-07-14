package problem_connect_all;
import java.util.*;

public class Bus_num {
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter a num");
        int num=sc.nextInt();
        int last=0;
        int div=0;
        last=num%10;
        div=num/7;

        if(div==0 || last==7){
            System.out.println("Bus number");
        }
        else{
            System.out.println("not bus number");
        }
    }
}
