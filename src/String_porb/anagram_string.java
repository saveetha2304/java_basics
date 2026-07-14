package String_porb;
import java.util.*;

public class anagram_string {
    public static void main(String[] args) {
        String str1="listen";
        String str2="silent";
        boolean isanagram=false;
        if(str1.length()==str2.length())
        Arrays.sort(str1.toCharArray());
        Arrays.sort(str2.toCharArray());



       for(int i=0;i<str1.length();i++){
           for(int j=0;j<str2.length();j++){
               char a1=str1.charAt(i);
               char a2=str2.charAt(j);
               if(a1==a2){
                   isanagram=true;
               }
           }

       }
        if (isanagram=true){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }

    }
}
