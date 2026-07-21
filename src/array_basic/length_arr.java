package array_basic;
import java.util.*;

public class length_arr {
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter a arr value");
        int[] arr=new int[4];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr.length);
        }
    }
}
