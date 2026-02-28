package sorting;

import java.util.Scanner;

public class BubbleSort {
   public static void main(String[] args) {
    
     Scanner sc=new Scanner(System.in);
    BubbleSort bsort=new BubbleSort();
    System.out.print("Enter the size of the array: ");
    int n=sc.nextInt();
    int arr[]=new int[n];
    System.out.print("Enter the elements of the array: ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
    System.out.println("Befor swapping: ");    
    for(int i=0;i<n;i++){
        System.out.println(arr[i]);
    }
    System.out.println("After swapping: ");
    int result[]=bsort.bubbleSort(arr);
    for(int i=0;i<result.length;i++){
        System.out.println(result[i]);
    }
   }
   
   public int[] bubbleSort(int arr[]){
    for(int i=0;i<arr.length-1;i++){
        int swap=0;
        for(int j=0;j<arr.length-1-i;j++){
            if(arr[j]>arr[j+1]){
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
                swap++;
            }
        }
        if(swap==0){
            break;
        }
    }
    return arr;
   }
}
