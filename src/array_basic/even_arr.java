package array_basic;

import java.util.Scanner;

public class even_arr {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a arr size");
        int[] arr=new int[5];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++) {
            if (arr[i] % 2 == 0) {
                System.out.println("even");

            }
        }


    }
}
