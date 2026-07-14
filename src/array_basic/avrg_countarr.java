package array_basic;
import java.util.*;

public class avrg_countarr {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[7];
        int count=0;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];

        }
        int arg=sum/arr.length;

        for(int i=0;i<arr.length;i++){
            if(arr[i]>arg){
                count++;

            }

        }
        System.out.println(count);

    }
}
