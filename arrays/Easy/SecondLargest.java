package arrays.Easy;

import java.util.Scanner;

public class SecondLargest {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n=sc.nextInt();
        int [] arr=new int[n];
        System.out.println("Enter the elements of the array: ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int result1=SecondLargest(arr);
        System.out.println(result1);
        int result2=secondSmallest(arr);
        System.out.println(result2);
}
    public static int SecondLargest(int arr[]){
        int largest=arr[0];
        int seclarge=Integer.MIN_VALUE;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>largest){
                seclarge=largest;
                largest=arr[i];
            }
            else if(arr[i]<largest && arr[i]>seclarge){
                seclarge=arr[i];
            }
        }
        return seclarge;
    }
    public static int secondSmallest(int arr[]){
        int smallest=arr[0];
        int secsmall=Integer.MAX_VALUE;
        for(int i=1;i<arr.length;i++){
            if(arr[i]<smallest){
                secsmall=smallest;
                smallest=arr[i];
            }
            else if(arr[i]>smallest && arr[i]<secsmall){
                secsmall=arr[i];
            }
        }
        return secsmall;
    }
}
