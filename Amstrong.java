package crt;
import java.util.*;
public class Amstrong {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = s.nextInt();
        int m = n;
        int p = n;
        int cube=0;
        int count= 0;
        while(m>0){
            m/=10;
            count++;
        }
        while(n>0)
        {
            int digit = n%10;
            cube+=Math.pow(digit,count);
            n = n/10;
        }
        System.out.println((cube==p)?"This is amstrong number":"This is not a amstrong  number");
    }
}
