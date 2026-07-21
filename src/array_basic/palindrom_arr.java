package array_basic;

public class palindrom_arr {
    public static void main(String[] args){
        int [] arr={1,2,1,6};
         int [] temp=new int [arr.length];
        int [] rev=new int [4];
        for(int i=0;i<arr.length;i++) {
            rev[i] = arr[arr.length-1-i];
        }
        int count=0;
        for(int i=0;i<rev.length;i++){

               if(rev[i]==arr[i]){
                   count ++;

               }

           }
        if(count==arr.length){
            System.out.println("palindrom");
        }
        else{
            System.out.println("not palindrome");
        }
    }
}
