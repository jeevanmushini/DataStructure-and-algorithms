package arrays.Medium;

import java.util.HashMap;

public class CountLongestSumWithK {
    public static void main(String[] args) {
        int arr[]={1,2,3,-3,1,1,1,4,2,-3};
        int result=countKSum(arr,3);
        System.out.println(result);
    }

    public static int countKSum(int arr[],int k){
        int n=arr.length;
        int sum=0,count=0;
        HashMap<Integer,Integer> hm=new HashMap<>();
        hm.put(0,1);
        for(int i=0;i<n;i++){
            sum+=arr[i];
            int rem=sum-k;
            if(hm.containsKey(rem)){
                count+=hm.get(rem);
            }
            hm.put(sum,hm.getOrDefault(sum,0)+1);
        }
        return count;
    }
}
