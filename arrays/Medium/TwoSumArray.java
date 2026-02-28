package arrays.Medium;

import java.util.HashMap;

public class TwoSumArray {
    public static void main(String[] args) {
        int arr[]={1,1,2,2,6,8};
        int[]result=checkTwoSum(arr, 14);
        System.out.println(result[0]+" "+result[1]);
    }
    public static int[] checkTwoSum(int arr[],int target){
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int a=arr[i];
            int more=target-a;
            if(hm.containsKey(more)){
                return new int[]{i,hm.get(more)};
            }
            hm.put(a, i);
        }
        return new int[]{-1,-1}; 

}
}