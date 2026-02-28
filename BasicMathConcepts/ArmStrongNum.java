package BasicMathConcepts;

public class ArmStrongNum {
    public static void main(String[] args) {
        System.out.println((boolean)ArmStrong(35));
    }

    public static boolean  ArmStrong(int num){
        int dup=num;
        int sum=0;
        while(num>0){
            int lastDigit=num%10;
            sum=sum+(lastDigit*lastDigit*lastDigit);
            num=num/10;
        }
        if(sum==dup){
            return true;
        }
        else{
            return false;
        }
    }
    
}
