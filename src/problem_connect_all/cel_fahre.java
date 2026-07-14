package problem_connect_all;
import java.util.*;

public class cel_fahre {
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter celsius");
        int cel=sc.nextInt();
        if (cel!=0){
            int M =(cel*9/5)+32;
            System.out.println(M);
        }
    }
}
