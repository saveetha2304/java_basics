package array_basic;
import java.util.*;



public class positive {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int [] arr=new int[4];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        boolean is_positive=true;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
                is_positive=false;
            }

        }
        if(is_positive==true){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }



    }
}
