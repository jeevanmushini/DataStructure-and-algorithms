package BasicMathConcepts;

import java.util.Scanner;

public class euclidian {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the first number:");
        int a=sc.nextInt();
        System.out.print("Enter the second number:");
        int b=sc.nextInt();
        euclidian euclid=new euclidian();
        System.out.println(euclid.euclidianGcf(a, b));
    }
    public int euclidianGcf(int n1,int n2){
        while(n1>0 && n2>0){
            if(n1>n2) n1=n1%n2;
            else n2=n2%n1;
        }
        if(n1==0) return n2;
        else return n1;
    }
}
