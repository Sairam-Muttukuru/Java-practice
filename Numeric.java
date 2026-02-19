package crt;
import java.util.*;
public class Numeric{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n= s.nextInt();
        
        for(int rows=0;rows<n;rows++){
            for(int space=n;space>=rows+1;space--){
                System.out.print(" ");

            }
            for(int star=0;star<=rows;star++){
                System.out.print("* ");
            }
            System.out.println();

        }
         for (int rows = n - 2; rows >= 0; rows--) {
          
            for (int space = n; space >= rows + 1; space--) {
                System.out.print(" ");
            }
        
            for (int star = 0; star <= rows; star++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}




