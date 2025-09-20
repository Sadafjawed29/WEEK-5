public class HexadecimalintoDecimal {
    public static void main(String[] args) {
        String s="A95";
        int decimal=0,base=1;
        int len=s.length();
        for(int i=len-1;i>=0;i--){
            char ch=s.charAt(i);
            int value=0;
            switch(ch){
                case'0' : value=0;
                break;
                case'1' : value=1;
                break;
                case'2' : value=2;
                break;
                case'3' : value=3;
                break;
                case'4' : value=4;
                break;
                case'5' : value=5;
                break;
                case'6' : value=6;
                break;
                case'7' : value=7;
                break;
                case'8' : value=8;
                break;
                case'9' : value=9;
                break;
                case'A' : value=10;
                break;
                case'B' : value=11;
                break;
                case'C' : value=12;
                break;
                case'D' : value=13;
                break;
                case'E' : value=14;
                break;
                case'F' : value=15;
                break;
                default:System.out.println("Invalid character:");
            }
            decimal=decimal+base*value;
            base*=16;
        }
        System.out.println(decimal);
    }
    
}
