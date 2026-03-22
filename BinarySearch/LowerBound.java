package BinarySearch;

public class LowerBound {
public static void main(String[] args) {
    int arr[]={1,2,3,4,5,6,7,8,9,10};
    int lowerBound=returnLowerBound(arr,5);

    System.out.println(lowerBound);
}

public static int returnLowerBound(int arr[],int target){
    int ans=arr.length;
    int low=0;
    int high=arr.length-1;

    while(low<=high){
        int mid=low+(high-low)/2;
        if(arr[mid]>=target){
            ans=mid;
            high=mid-1;
        }
        else{
            low=mid+1;
        }
    }
    return ans;
}
}
