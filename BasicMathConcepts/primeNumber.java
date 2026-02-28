package BasicMathConcepts;

import java.util.Scanner;

public class primeNumber {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the num to check:");
        int num=sc.nextInt();
        int count=0;
        for(int i=1;i*i<num;i++){
            if(num%i==0){
                count++;
                if(num/i!=i) {
                    count++;
                }
            }
        }
        if(count==2){
                System.out.println("the num "+num+" is a prime number");
            }
            else{
                System.out.println("the num "+num+" is not a prime number");
            }
    }
}
