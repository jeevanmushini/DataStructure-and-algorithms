package BinarySearch;

public class FirstAndLastOccurrence {

    public static void main(String[] args) {
        int arr[]={5,6,7,8,8,8,9,10};
        int first=returnFirst(arr,8);
        int second=returnLast(arr,8);
        System.out.println(first+" "+second);
    }

    public static int returnFirst(int arr[],int target){
        int n=arr.length;
        int low=0;
        int high=n-1;
        int first=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                first=mid;
                high=mid-1;
            }
            else if(arr[mid]>target){
                high=mid-1;
            }
            else{
                low=mid+1;;
            }
        }
        return first;

    }
    public static int returnLast(int arr[],int target){
        int n=arr.length;
        int low=0;
        int high=n-1;
        int last=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                last=mid;
                low=mid+1;
            }
            else if(arr[mid]>target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return last;
    }
}
