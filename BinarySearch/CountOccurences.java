package BinarySearch;

public class CountOccurences {

    public static void main(String[] args) {
        int arr[]={1,2,3,3,3,3,3,4,5};
        int first=returnFirst(arr, 3);
        int second=returnLast(arr, 3);
        int count=second-first+1;
        System.out.println(count);
    }

    public static int returnFirst(int arr[],int x){
        int n=arr.length;
        int first=-1;
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==x){
                first=mid;
                high=mid-1;
            }
            else if(arr[mid]>x){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return first;
    }

    public static int returnLast(int arr[],int x){
        int n=arr.length;
        int last=-1;
        int low=0;
        int high=n-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==x){
                last=mid;
                low=mid+1;
            }
            else if(arr[mid]>x){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return last;
    }
}
