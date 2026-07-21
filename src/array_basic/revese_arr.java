package array_basic;
import java.util.*;

public class revese_arr {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[4];
        int[] newarr=new int[4];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int j=0;
        for(int i=arr.length-1;i>=0;i--){
            newarr[j]=arr[i];
            j++;

        }

        for(int i=0;i<newarr.length;i++) {

            System.out.println(newarr[i]+" ");
        }

    }


}
