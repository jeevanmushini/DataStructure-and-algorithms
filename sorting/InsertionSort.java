package sorting;

import java.util.Scanner;

public class InsertionSort {
 
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     InsertionSort isort=new InsertionSort();
     System.out.print("Enter the size of the array: ");
     int n=sc.nextInt();
     int arr[]=new int[n];
     System.out.println("Enter the elements of the array: ");
     for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
     }   
     System.out.println("Before swapping: ");
     for(int i=0;i<n;i++){
        System.out.print(arr[i]+" ");
        System.out.println();
     }
     int result[]=isort.insertionSort(arr);
     System.out.println("After swapping: ");
     for(int i=0;i<result.length;i++){
        System.out.print(result[i]+" ");
        System.out.println();
     }

    }
 
    public int[] insertionSort(int arr[]){
        for(int i=1;i<arr.length;i++){
            for(int j=i;j>=1;j--){
                if(arr[j-1]>arr[j]){
                    int temp=arr[j-1];
                    arr[j-1]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        return arr;
    }
}
