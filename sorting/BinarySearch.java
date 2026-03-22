package sorting;

public class BinarySearch {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9,10};
        int result=returnBinarySearch(arr, 7);
        System.out.println(result);
    }

    public static int returnBinarySearch(int arr[],int target){
        int low=0;
        int high=arr.length-1;
        int mid=0;
        while(low<=high){
            mid=(low+high)/2;
            if(arr[mid]==target) return mid;
            else if(target>arr[low]) low=mid;
            else high=mid;
        }
        return -1;
    }
}
