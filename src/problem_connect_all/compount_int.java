package problem_connect_all;
import java.util.*;


public class compount_int {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a principle");
        System.out.println("Enter a rate");
        System.out.println("Enter a year");
        double principle=sc.nextDouble();
        double rate=sc.nextDouble();
        int year=sc.nextInt();
        double amount=principle;
        for(int i=1;i<=year;i++){
           amount=amount+(amount*rate/100);
        }
        double ci=amount-principle;
        System.out.println(ci);

    }
}
