package array_basic;

public class intersection_arr {
    public static void main(String [] argss){
        int [] arr1={1,2,3};
        int [] arr2={4,5,3};
        for(int i=0;i<arr1.length;i++){
            for(int j=0;j<arr2.length;j++){
                if(arr1[i]==arr2[j]){
                    System.out.println(arr1[i]);
                }
            }
        }
    }
}
