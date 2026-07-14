package leedcode_prob;

public class addtwo_num {
    public static void main(String[]args){
        int [] l1={2,4,3};
        int [] l2={5,6,4};
        int [] res=new int [l1.length];
        int carray=0;
        int n=l1.length;

        for(int i=l1.length-1;i>=0;i--){
            System.out.print(l1[i]);
        }
        System.out.println(" ");
        for(int i=l2.length-1;i>=0;i--){
            System.out.print(l2[i]);
        }
        for(int i=n-1;i>=0;i--){
            int sum=l1[i]+l2[i]+carray;
            res[i]=sum%10;
            carray=sum/10;
            System.out.println("");
        }
        for(int i=res.length-1;i>=0;i--)
        System.out.print(res[i]);


    }
}
