package array_basic;

public class missing_elsment {
    public static void main(String []args){
        int [] arr={1,2,4,5,6};
        int last=6;
        int sum1=last*(last+1)/2;
        int sum2=0;
        for(int i=0;i<arr.length;i++){
            sum2=sum2+arr[i];
        }
        int missing=sum1-sum2;
        System.out.println(missing);
    }
}
