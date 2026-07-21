package array_basic;
import java.util.*;

public class even_count {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[4];
        int count=0;

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                count++;
            }
        }
        System.out.println(count);
    }

}
