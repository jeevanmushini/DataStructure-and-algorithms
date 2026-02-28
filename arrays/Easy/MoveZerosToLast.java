package arrays.Easy;
import java.util.Scanner;

public class MoveZerosToLast {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the elements of the array: ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int result[]=moveLast(arr);
       for(int i:result){
        System.out.print(i+" ");
       }
    }
    
    public static int[] moveLast(int arr[]){
        int j=0;
        if(arr.length<=1){
            return arr;
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                j=i;
                break;
            }
        }
        for(int i=j+1;i<arr.length;i++){
            if(arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
        }
        return arr;
    }
}
