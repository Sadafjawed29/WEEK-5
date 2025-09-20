
public class Reversenumber {
    public static void main(String[] args) {
        int n=345 , r;
        String s="";
        while(n>0){
            r=n%10;
            n=n/10;
            s=s+r;
        }
        System.out.println(s);
        
    }
    
}
