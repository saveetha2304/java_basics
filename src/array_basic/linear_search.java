package array_basic;
import java.util.*;

public class linear_search {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("key");
        int [] arr=new int[4];
        int key =sc.nextInt();

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            if(key==arr[i]){

            }

        }
        System.out.println("linear search");
    }
}
