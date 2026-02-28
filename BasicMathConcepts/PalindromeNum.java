package BasicMathConcepts;

public class PalindromeNum {
    
    public static void main(String[] args) {
        System.out.println((boolean)Palindrome(121));
    }
    public static boolean  Palindrome(int num){
        int dup=num;
        int rev=0;
        while(num>0){
            int lastDigit=num%10;
            num=num/10;
            rev=(rev*10)+lastDigit;
        }
        if(rev==dup) return true;
        else return false;
    }
}
