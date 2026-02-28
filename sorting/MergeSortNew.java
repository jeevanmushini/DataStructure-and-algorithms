package sorting;

import java.util.Scanner;

public class MergeSortNew{
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter the size of the array: ");
     int n=sc.nextInt();
     Integer[] array=new Integer[n];
     System.out.println("Enter the elements of the array: ");
     for(int i=0;i<array.length;i++){
        array[i]=sc.nextInt();
     }
     System.out.println("Before Swapping: "); 
     for(int i=0;i<array.length;i++){
        System.out.print(array[i]+" ");
     }  
     System.out.println();
     Integer[] output=mergesort(array);
     System.out.println("After swapping: ");
     for(int i=0;i<output.length;i++){
        System.out.print(output[i]+" ");
     }
    }

    public static Integer[] mergesort(Integer[] arr){
        int mid=arr.length/2;
        Integer[] left=new Integer[mid];
        Integer[] right=new Integer[arr.length-mid];
    if(arr.length<=1){
        return arr;
    }
        for(int i=0;i<mid;i++){
            left[i]=arr[i];
        }
        for(int i=mid;i<arr.length;i++){
            right[i-mid]=arr[i];
        }

        left=mergesort(left);
        right=mergesort(right);
        return merge(left,right);
    }

    public static Integer[] merge(Integer[] left,Integer[] right){
        Integer[] result=new Integer[left.length+right.length];
        int i=0,j=0,k=0;
        while(i<left.length && j<right.length){
            if(left[i]<=right[j]){
                result[k++]=left[i++];
            }
            else{
                result[k++]=right[j++];
            }
        }
        while(i<left.length){
            result[k++]=left[i++];
        }
        while(j<right.length){
            result[k++]=right[j++];
        }
        return  result;
    }
}