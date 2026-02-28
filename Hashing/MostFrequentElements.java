package Hashing;
import java.util.HashMap;
import java.util.Scanner;

public class MostFrequentElements {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        HashMap<Integer,Integer> hash=new HashMap<>();
        System.out.print("Enter the size of the array: ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements of the array: ");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
            hash.put(arr[i],hash.getOrDefault(arr[i],0)+1);
        }

        System.out.println(hash);

    }
}
