
public class Sumofdigits {
    public static void main(String[] args) {
        int n=198, sum=0;
        while(n>0){
             int rem=n%10;
             sum=sum+rem;
             n=n/10;
            
        }
        System.out.println("Sum of the digits is "+sum);
    }
    
}
