package Hashing;

import java.util.Scanner;

public class FrequencyCountArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.print("Enter the elements of the array: ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        FrequencyCountArray frequency=new FrequencyCountArray();
       int[] freq= frequency.frequencyCount(arr);
        for(int i=0;i<freq.length;i++){
            System.out.println(i+" -> "+freq[i]);
        }
    }
    public int[] frequencyCount(int[] arr){
        int[] hashArray=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            hashArray[arr[i]]+=1;
        }
        return hashArray;
    }
}
