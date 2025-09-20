
public class Palindromeofstring {
    public static void main(String[] args) {
         String s1="EYE";
         String s="";
         int len=s1.length();
         for(int i=0;i<len;i++){
             s=s1.charAt(i)+s;
         }
         if(s1.equals(s))
             System.out.println("Palind");
         else
             System.out.println("Not palind");
    }
    
}
