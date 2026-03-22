package BinarySearch;

public class FloorAndCeilWithBs {

    public static void main(String[] args) {
        int arr[]={5,10,15,20,25,30};
        int floor=returnFloor(arr, 17);
        int ceil=returnCeil(arr, 17);
        System.out.println(floor+" "+ceil);
    }

    public static int returnCeil(int arr[],int target){
        int n=arr.length;
        int low=0;
        int high=n-1;
        int ceil=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]>=target){
                ceil=arr[mid];
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ceil;
    }

    public static int returnFloor(int arr[],int target){
        int n=arr.length;
        int low=0;
        int high=n-1;
        int floor=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]<=target){
                floor=arr[mid];
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return floor;
    }
}
