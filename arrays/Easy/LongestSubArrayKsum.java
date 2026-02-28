package arrays.Easy;

public class LongestSubArrayKsum {
 public static void main(String[] args) {
    int arr[]={1,2,3,1,1,2,2,3,3,4,4};
    int result=longestSubArrayForKSum(arr, 3);
    System.out.println(result);
 }  
 public static int longestSubArrayForKSum(int arr[],int k){
    int n=arr.length;
    int left=0,sum=0,maxlen=0;
    for(int right=0;right<n;right++){
         sum+=arr[right];
         while(left<=right &&  sum>k){
            sum-=arr[left];
            left++;
         }
         if(sum==k){
            maxlen=Math.max(maxlen, right-left+1);
         }
    }
    return maxlen;
 } 
}
