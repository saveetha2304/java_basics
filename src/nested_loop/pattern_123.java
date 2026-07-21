package nested_loop;

public class pattern_123 {
    public static void main(String[]args){
        for (int i = 1; i <= 4; i++) {
           for (int j = i; j >= 1; j--) {
               System.out.print(i);
           }
          System.out.println();
        }

   }
}
