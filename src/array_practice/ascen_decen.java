package array_practice;

public class ascen_decen {
    public static void main(String []args){
        int [] arr={2,1,6,4,5,7};
        for (int i=0;i<arr.length/2;i++){
            for(int j=i+1;j<arr.length/2;j++){
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        for (int i=0;i<arr.length/2;i++){
            System.out.print(arr[i]);
        }
        System.out.println("  ");
        for(int i=arr.length/2;i<arr.length;i++){
            for(int j=arr.length/2+1;j<arr.length;j++){
                if(arr[i]<arr[j]){}
                int temp1=arr[i];
                arr[i]=arr[j];
                arr[j]=temp1;
            }

        }

        for(int i=arr.length/2;i<arr.length;i++){
            System.out.print(arr[i]);
            System.out.println(" ");
        }
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
    }
}
