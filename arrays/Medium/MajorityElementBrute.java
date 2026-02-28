package arrays.Medium;

import java.util.HashMap;

public class MajorityElementBrute {
    public static void main(String[] args) {
        int arr[]={1,0,2,2,2,2,0};
        System.out.println(checkMajority(arr));
    }
    public static int checkMajority(int arr[]){
        int element=0;
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(count==0){
                 element=arr[i];
                count++;
                }
            else if(arr[i]==element) count++;
            else count--;
        }
        int secondcount=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==element) secondcount++;
        }
        if(secondcount>(arr.length)/2) return element;
        else return-1;
    }
}
