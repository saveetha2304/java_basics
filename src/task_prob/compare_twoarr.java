package task_prob;

public class compare_twoarr {
    public static void main(String[]args){
        int[]arr1={2,7,11,15};
        int[]arr2={15,11,7,2};
        if(arr1.length==arr2.length){
            System.out.println(arr1.length);
            System.out.println(arr2.length);
        }
        boolean isequal=true;
        for(int i=0;i<arr1.length;i++){



                if(arr1[i]!=arr2[i]){
                   isequal=false;
                    break;
                }

                }
        if(isequal){
            System.out.println("equal");
        }
        else{
            System.out.println("not equal");
            }
    }

}

