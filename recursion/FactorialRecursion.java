package recursion;

import java.util.Scanner;

public class FactorialRecursion {
    
    public static void main(String[] args) {
        FactorialRecursion rec=new FactorialRecursion();
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n=sc.nextInt();
        System.out.println(rec.factorial(n));
    }

    public int factorial(int n){
        if(n==0||n==1){
            return 1;
        }
        else{
            return n*factorial(n-1);
        }
    }
}
