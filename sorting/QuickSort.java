package sorting;
import java.util.Scanner;

public class QuickSort{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n=sc.nextInt();
        int array[]=new int[n];
        System.out.println("Enter the elements of the array: ");
        for(int i=0;i<n;i++){
            array[i]=sc.nextInt();
        }
        System.out.print("Before sorting: ");
        for(int i:array){
            System.out.print(i +" ");
        }
        System.out.println();
        System.out.print("After sorting: ");
        quickSort(array, 0, array.length-1);
        for(int i:array){
            System.out.print(i+" ");
        }
        
    }
    public static void quickSort(int[] arr,int start,int end){
        if(start<end){
        int Pindex=partition(arr,start,end);
        quickSort(arr, start, Pindex-1);
        quickSort(arr, Pindex+1, end);
        }
    }
    private static int partition(int[] arr, int start, int end) {
       int pivot=end;
       int i=start-1;
       for(int j=start;j<=end-1;j++){
        if(arr[j]<=arr[pivot]){
            i++;
            int temp=arr[j];
            arr[j]=arr[i];
            arr[i]=temp;
        }
       }
       i++;
       int temp=arr[pivot];
       arr[pivot]=arr[i];
       arr[i]=temp;
       return i;
    }
}