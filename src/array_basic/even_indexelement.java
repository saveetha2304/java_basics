package array_basic;
import java.util.*;

public class even_indexelement {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[4];


        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            if(i%2==0){
               System.out.println(arr[i]);
            }
        }

    }
}
