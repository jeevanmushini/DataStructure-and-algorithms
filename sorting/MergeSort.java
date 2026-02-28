package sorting;

import java.util.ArrayList;
import java.util.Scanner;

public class MergeSort {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        MergeSort merge=new MergeSort();
        System.out.print("Enter the size of the array: ");
        int n=sc.nextInt();
        Integer arr[]=new Integer[n];
        int low=0;
        int high=arr.length-1;
        System.out.print("Enter the elements of the array: ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Before swapping: ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
            System.out.println();
        }
        merge.mergesort(arr, low, high);
        System.out.println("After swapping: ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
            System.out.println();
        }
    }

    public void mergesort(Integer[] arr,int low,int high){
        if(low>=high){
            return;
        }
        int mid=(low+high)/2;
        mergesort(arr,low,mid);
        mergesort(arr,mid+1,high);
        merge(arr,low,mid,high);

    }
    public void merge(Integer arr[],int low,int mid,int high){
        int left=low;
        int right=mid+1;
        ArrayList<Integer> list=new ArrayList<>();
        while(left<=mid && right<=high){
            if(arr[left]<arr[right]){
                list.add(arr[left]);
                left++;
            }
            else{
                list.add(arr[right]);
                right++;
            }
        }
        while(left<=mid){
            list.add(arr[left]);
            left++;
        }
        while(right<=high){
            list.add(arr[right]);
            right++;
        }
        for(int i=0;i<list.size();i++){
            arr[low+i]=list.get(i);
        }
    }
    
}
