package sorting;

import java.util.Scanner;

public class SelectionSort {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        SelectionSort sort=new SelectionSort();
        System.out.print("Enter the size of the array: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.print("Enter the elements of the array: ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Before sorting: ");
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }
        int[] result=sort.selectionSort(arr);
        System.out.print("After sorting: ");
        for(int i=0;i<result.length;i++){
            System.out.println(result[i]);
        }
    }

    public int[] selectionSort(int arr[]){

        for(int i=0;i<arr.length-1;i++){
                int mini=i;
                for(int j=i+1;j<arr.length;j++){
                    if(arr[j]<arr[mini]){
                        mini=j;
                    }
                }
                int temp=arr[i];
                        arr[i]=arr[mini];
                        arr[mini]=temp;
        }
        return arr;
        
    }
    
}
