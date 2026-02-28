package BasicMathConcepts;

public class RevOfNum {
    public static void main(String[] args) {
        System.out.println(ReversedNumber(7789));
    }
    public static int ReversedNumber(int num){
        int rev=0;
        while(num>0){
            int lastDigit=num%10;
            num=num/10;
            rev=(rev*10)+lastDigit;
        }
        return rev;
    }

}
