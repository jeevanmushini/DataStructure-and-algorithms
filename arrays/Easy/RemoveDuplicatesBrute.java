package arrays.Easy;

import java.util.LinkedHashSet;
import java.util.Scanner;

public class RemoveDuplicatesBrute {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of the array");
        int n=sc.nextInt();
        Integer[] arr=new Integer[n];
        System.out.println("Enter the elements of the array: ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Integer[] result=checkDuplicates(arr);
        for(int i=0;i<result.length;i++){
            System.out.print(result[i]+" ");
        }
        System.out.println();
        System.out.println(result.length);
    }
    public static Integer[] checkDuplicates(Integer arr[]){
        LinkedHashSet<Integer> hs=new LinkedHashSet<>();
        for(int i=0;i<arr.length;i++){
            hs.add(arr[i]);
        }
        return hs.toArray(new Integer[0]);
    }
}
