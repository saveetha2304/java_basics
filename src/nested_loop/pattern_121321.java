package nested_loop;


public class pattern_121321 {
    public static void main(String[]args) {
        int a=9;
        for (int i = 9; i >= 1; i-=2) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(i+ " ");
            }
            System.out.println();
        }
    }
}

