package leedcode_prob;

public class celcius_kelvinfar {
    public static void main(String[] args) {
        double celsius=36.50;
        double kelvin = celsius+273.15;
        double fahrenheit = celsius*1.80+32.00;
        double [] ans=new double [2];
        for (int i=0;i<ans.length;i++){
            ans[0]=kelvin;
            ans[1]=fahrenheit;
            System.out.print(ans[i]+",");

        }
    }
}
