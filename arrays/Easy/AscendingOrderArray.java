package arrays.Easy;

import java.util.Scanner;

public class AscendingOrderArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the elements of the array: ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(sortedTrue(arr));
    }

    public static boolean sortedTrue(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]<=arr[i+1]){
                }
            else
                return false;
        }
        return true;
    }
}
