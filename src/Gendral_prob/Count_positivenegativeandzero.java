package Gendral_prob;
import java.util.*;

public class Count_positivenegativeandzero {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        int Ns=sc.nextInt();
        System.out.println("Enter a Ns");
        for (int i=1;i<=Ns;i++){
            System.out.println(i);
            if (i>=0){
                System.out.println("positive number");
            }
            else if(i<=0){
                System.out.println("negative");
            }
        }
    }
}
