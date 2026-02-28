package recursion;

import java.util.Scanner;

public class fibonocciWithRecursion {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    fibonocciWithRecursion recursion= new fibonocciWithRecursion();
    System.out.print("Enter the number: ");
    int n=sc.nextInt();
    System.out.println(recursion.fibonocci(n));        
    }

    public int fibonocci(int n){
        if(n<=1){
            return n;
        }
        int first=fibonocci(n-1);
        int second=fibonocci(n-2);
        return first+second;
    }
}
