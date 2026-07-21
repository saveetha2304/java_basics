package array_basic;
import java.util.*;

public class index_arrvalue {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a arr size");
        int[] arr=new int[5];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){

            System.out.println(i + "->" + arr[i]);

        }

    }

}

