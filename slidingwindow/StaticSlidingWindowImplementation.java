package slidingwindow;

import java.util.ArrayList;

public class StaticSlidingWindowImplementation {

    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9};
        ArrayList<Integer> resArray=SlidingWindow(arr, 3);
        System.out.println(resArray);
    }

    public static ArrayList<Integer> SlidingWindow(int arr[],int k){

        int left=0;
        int windowsum=0;
        ArrayList<Integer> result=new ArrayList<>();
        for(int right=0;right<arr.length;right++){
            windowsum+=arr[right];
            while((right-left)+1>k){
                windowsum-=arr[left];
                left++;
            }
            if((right-left)+1==k){
                result.add(windowsum);
            }
        }
        return result;
    }
}
