package recursion;
import java.util.Scanner;

public class SumOfNNumbers {

    public static void main(String[] args) {
        SumOfNNumbers sum=new SumOfNNumbers();
        System.out.print("Enter the number: ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sum.sumOfNNumbers(n,0);
    }

    public void sumOfNNumbers(int i,int sum){
        if(i<1){
            System.out.println(sum);
            return;
        }
        sumOfNNumbers(i-1,sum+i);
        

    }
}
