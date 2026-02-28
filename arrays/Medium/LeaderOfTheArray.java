package arrays.Medium;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class LeaderOfTheArray {
    public static void main(String[] args) {
        int arr[]={10,22,12,3,0,6};
        ArrayList<Integer> result=findTheLeaders(arr);
        for(int i:result){
            System.out.print(i+" ");
        }
    }
    public static ArrayList<Integer> findTheLeaders(int arr[]){
        int n=arr.length;
        ArrayList<Integer> ans=new ArrayList<>();
        //first we are suppossing max is negative infinity
        int max=Integer.MIN_VALUE;
        //checking whether the element is greater than max to find the leader
        for(int i=n-1;i>=0;i--){
            if(arr[i]>max){
             ans.add(arr[i]);   
            }
            max=Math.max(max,arr[i]);
        }
        Collections.reverse(ans);
        return ans;
    }
}
