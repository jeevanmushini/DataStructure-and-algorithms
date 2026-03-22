package arrays.Hard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FourSum {
    public static void main(String[] args) {
        int arr[]={1,0,-1,0,-2,2};
        ArrayList<ArrayList<Integer>> output=returnFourSum(arr,0);
        System.out.println(output);
    }

    public static ArrayList<ArrayList<Integer>> returnFourSum(int nums[],int target){
        ArrayList<ArrayList<Integer>> result=new ArrayList<>();
        int n=nums.length;
        Arrays.sort(nums);
        for(int i=0;i<n-3;i++){
            if(i>0 && nums[i-1]==nums[i]) continue;

            for(int j=i+1;j<n-2;j++){
                if(j!=i+1 && nums[j-1]==nums[j]) continue;
                int k=j+1;
                int l=n-1;
                while(k<l){
                    long sum=(long) nums[i]+nums[j]+nums[k]+nums[l];
                   if(sum==target){
                    result.add(new ArrayList<>(List.of(nums[i],nums[j],nums[k],nums[l])));
                    k++;
                    l--;
                    while(k<l && nums[k-1]==nums[k]) k++;
                    while(k<l && nums[l]==nums[l+1]) l--;
                   }
                   else if(sum<target) k++;
                   else l--;
                }
        }
    }
    return result;
}

}