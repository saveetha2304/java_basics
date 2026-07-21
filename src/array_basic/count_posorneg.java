package array_basic;


import java.util.Scanner;

public class count_posorneg {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[3];
        int count1=0;
        int count2=0;

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
           if(arr[i]>0){
               count1++;

           }
            if(arr[i]<0){
               count2++;

           }

        }
        System.out.println("positive"+count1);
        System.out.println("negative"+count2);


    }
}
