public class Convertintohexadecimal {
    public static void main(String[] args) {
        int n=186 ,r;
        String s="";
        while(n>0){
            r=n%16;
            n=n/16;
            if(r<10)
                s=r+s;
            else if(r==10)
                s='A'+s;
            else if(r==11)
                s='B'+s;
            else if(r==12)
                s='C'+s;
            else if(r==13)
                s='D'+s;
            else if(r==14)
                s='E'+s;
            else if(r==15)
                s='F'+s;
             }
        System.out.println(s);
    }
    
}
