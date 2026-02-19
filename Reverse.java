package crt;
import java.util.*;
public class Reverse {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = s.nextInt();
        int m = n;
        int reverse = 0;
        while(n>0){
            int digit = n%10;
            reverse = reverse*10+digit;
            n = n/10;
        }
        System.out.println("Reverse of "+m+"is : "+reverse);
    }
}
