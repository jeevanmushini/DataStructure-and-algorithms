package arrays.Easy;
import java.util.Scanner;

public class ConsecutiveOnes {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the elements of the array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int result=consecutiveOnes(arr);
        System.out.println(result);
    }
    public static int consecutiveOnes(int arr[]){
        int max=0;
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                count+=1;
            }
            else{
                count=0;
            }
            max=Math.max(max, count);
        }
        return max;
    }
}
