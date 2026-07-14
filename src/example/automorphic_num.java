package example;
import java.util.*;

public class automorphic_num {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int num=sc.nextInt();
        int squre=num*num;
        int last=squre%10;
        if(last==num){
            System.out.println("automorphic");
        }
        else{
            System.out.println("not automorphic");
        }
    }
}
