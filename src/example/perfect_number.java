package example;
import java.util.*;

public class perfect_number {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int sum=0;

       for(int i=1;i<=num/2;i++){

           if(num%i==0){
               System.out.println(i+" ");

               sum=sum+i;
           }
       }

        System.out.println(sum);
       if(sum==num){
           System.out.println(num+"perfect");
       }
    }
}
