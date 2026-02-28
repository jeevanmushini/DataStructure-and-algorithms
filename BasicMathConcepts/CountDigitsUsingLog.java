package BasicMathConcepts;

public class CountDigitsUsingLog {
    public static void main(String[] args) {
        System.out.println((int)UsingLogApproach(7789));
    }
    public static int UsingLogApproach(Integer num){
        if(num==0) {
            return 1;
        }
        return (int) Math.floor(Math.log10(num))+1;
    }
    
}
