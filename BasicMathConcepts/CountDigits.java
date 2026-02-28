package BasicMathConcepts;
public class CountDigits{
    public static void main(String[] args) {
        Integer NoOfDInteger=countNum(7789);
        System.out.println(NoOfDInteger);
    }

    public static Integer countNum(int n){
        int count=0;
        while(n>0){
            int lastDigit=n%10;
            count+=1;
            n=n/10;   
        }
        return count;
    }
}