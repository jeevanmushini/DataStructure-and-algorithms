package arrays.Easy;

import java.util.HashMap;

public class LongestSubArray {
 
    public static void main(String[] args) {
     
            int arr[]={1,2,3,1,1,1,4,2,3};
            int result=LongestSubArrayForK(arr, 3);
            System.out.println(result);
    }

    public static int LongestSubArrayForK(int arr[],int k){
        int n=arr.length;
        int sum=0,maxlen=0;
        HashMap<Integer,Integer>  hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(sum==k){
                maxlen=Math.max(maxlen,i+1);
            }
             int rem=sum-k;
             if(hm.containsKey(rem)){
                maxlen=Math.max(maxlen,i-hm.get(rem));
             }

             if(!hm.containsKey(sum)){
                hm.put(sum,i);
             }
        }
        return maxlen;
    }
    
}
