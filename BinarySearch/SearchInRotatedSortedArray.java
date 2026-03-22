package BinarySearch;

public class SearchInRotatedSortedArray {

    public static void main(String[] args) {
        int arr[]={4,5,6,7,0,1,2};
        int result=searchElement(arr, 0);
        System.out.println(result);
    }
    public static int searchElement(int arr[],int target){
        int n=arr.length;
        int index=-1;
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;

            if(arr[mid]==target){
                index=mid;
            }
            if(arr[low]<arr[mid]){
                if(arr[low]<=target && target<=arr[mid]){
                    high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }
            else{
                if(arr[mid]<=target && target<=arr[high]){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
            }
        }
        return index;
    }
}
