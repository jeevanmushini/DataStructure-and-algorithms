package arrays.Easy;

import java.util.Scanner;

public class LeftRotateArrayByKElements {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the elements of the array: ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter the no of elements you want to shift: ");
        int k=sc.nextInt();
        int[] result=leftRotateKElements(arr, k);
        for(int i:result){
            System.out.print(i+" ");
        }
    }
    public static int[] leftRotateKElements(int arr[],int k){
        k=k%arr.length;
        if(arr.length<=1){
            return arr;
        }
        int temp[]=new int[arr.length];
        for(int i=arr.length-k;i<arr.length;i++){
            temp[i-(arr.length-k)]=arr[i];
        }
        for(int i=0;i<arr.length-k;i++){
            temp[i+k]=arr[i];
        }
        return temp;
    }
}
