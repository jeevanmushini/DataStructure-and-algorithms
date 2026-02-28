package arrays.Medium;

public class MaximumSumSubarray {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8};
        int result=MaximumSum(arr);
        System.out.println(result);
    }
    public static int MaximumSum(int arr[]){
        int max=0;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum=sum+arr[i];
            }
            max=Math.max(sum,max);
        }
        return max;
    }
}
