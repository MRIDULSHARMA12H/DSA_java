package StringConcepts;

import java.util.Scanner;

public class Binary {
    public static String dtb(int n){
        String s ="";
        if(n ==0) return "0";
        while(n>0){
            int rem = n%2;
            s = rem+s;
            n = n/2;
        }
        return s;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(dtb(n));
    }
}
