package crt;
public class Prime {
    public static void main(String[] args) {
        int count=0;
        int primecount=0;
        while(primecount<=500)
        {
            for(int i=2;i<=1000;i++)
            {
             count=0;
            for(int j=1;j<=1000;j++)
            {
                if(i%j==0)
                {
                    count++;
                }
            }
            if(count==2)
            {
                primecount++;
                System.out.println(i+" ");
           }
        }
    }
}
}
