package recursion;

import java.util.Scanner;

public class SumOfnNumbersFunctional {
    public static void main(String[] args) {
        SumOfnNumbersFunctional sum= new SumOfnNumbersFunctional();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n=sc.nextInt();
        System.out.println(sum.sum(n));
    }

    public int sum(int i){
        if(i==0){
            return 0;
        }
        else{
            return i+sum(i-1);
        }
    }
    
}
