package crt;
import java.util.*;
public class Sumofdigits {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:  ");
        int n = s.nextInt();
        int m = n;
        int sum=0;
        while(n>0){
            int digit = n%10;
            sum+=digit;
            n = n/10;
        }
        System.out.println("Sum of digits of "+m+"is :"+sum );
    }
}
