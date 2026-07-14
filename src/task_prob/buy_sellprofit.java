package task_prob;

public class buy_sellprofit {
    public static void main (String[]args){
        int[] arr={7,1,5,3,6,4};
        int min=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println(min);
        int max=0;
        for(int i=min;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println(max);
        int profit=max-min;
        System.out.println("profit = "+profit);

    }
}
