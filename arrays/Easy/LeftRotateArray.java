package arrays.Easy;

import java.util.Scanner;

public class LeftRotateArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the size of the array: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter the elements of the array: ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int result[]=leftRotate(arr);
        for(int i:result){
            System.out.print(i+" ");
        }
    }

    public static int[] leftRotate(int[] arr){
        if(arr.length<=1){
            return arr;
        }
        int temp=arr[0];
        for(int i=0;i<arr.length-1;i++){
          arr[i]=arr[i+1];
        }
        arr[arr.length-1]=temp;
        return arr;
    }
    
}
