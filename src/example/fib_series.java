package example;

import java.util.*;

public class fib_series {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int first=0;
        int second=1;
        int count=0;


        for(int i=2;i<n;i++){
            int next=first+second;
            first=second;
            second=next;
            count++;
            System.out.println(next);
        }
        System.out.println(count);

    }
}
