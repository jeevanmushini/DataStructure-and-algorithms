package arrays.Hard;

import java.util.HashMap;

public class LongestSubArraySumZero {
    public static void main(String[] args) {
        int arr[]={15,-2,2,-8,1,7,10,23};
        int result=returnLongestSumZero(arr);
        System.out.println(result);
    }

    public static int returnLongestSumZero(int arr[]){
        int n=arr.length;
        HashMap<Integer,Integer> hash=new HashMap<>();
        int maxlen=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(sum==0){
                return i+1;
            }
            else{
                hash.putIfAbsent(sum,i);
                if(hash.containsKey(sum)){
                    int length=i-hash.get(sum);
                    maxlen=Math.max(maxlen, length);
                }
            }
        }
        return maxlen;
    }
}
