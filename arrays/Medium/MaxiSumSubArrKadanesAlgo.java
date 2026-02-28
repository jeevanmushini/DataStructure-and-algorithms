package arrays.Medium;

public class MaxiSumSubArrKadanesAlgo {
    public static void main(String[] args) {
        int arr[]={-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(kadanesAlgo(arr));
    }
    public static int kadanesAlgo(int arr[]){
        int sum=0;
        int max=Integer.MIN_VALUE;
        for(int i:arr){
            sum+=i;
            max=Math.max(sum,max);
            if(sum<0) sum=0;
        }
        return max;
}
}
