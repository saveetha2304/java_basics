package array_basic;


import java.util.Arrays;

public class arrang_0 {
    public static void main(String[] args) {

        int[] arr = {2, 3, 0, 0, 2, 3};
        int[] result = new int[arr.length];

        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                result[j] = arr[i];
                j++;
            }
        }
        System.out.print(Arrays.toString(result));
        System.out.println("  ");
        for(int i=0;i<result.length;i++)
        System.out.print(result[i]);
    }
}