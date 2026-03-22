package BasicMathConcepts;

import java.util.Scanner;

public class LcmNumber {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the first num: ");
        int a=sc.nextInt();
        System.out.print("Enter the second num: ");
        int b=sc.nextInt();
        int lcm=(a>b)?a:b;
        int lcmnum=returnLcm(a, b, lcm);
        System.out.println(lcmnum);
        }

    public static int returnLcm(int a,int b,int c){
        if(c%a==0 && c%b==0){
            return c;
        }
        else{
            return returnLcm(a, b, c++);
        }
    }
}
