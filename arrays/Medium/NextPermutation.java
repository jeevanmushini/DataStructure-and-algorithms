package arrays.Medium;

public class NextPermutation {
    public static void main(String[] args) {
        int arr[]={1,3,5,4,2};
        int result[]=findNextPermutation(arr);
        for(int i:result){
            System.out.print(i+" ");
        }


    }
    public static int[] findNextPermutation(int arr[]){
        int n=arr.length;
        int i=n-2;
        //finding the pivot-i
        while(arr[i]>arr[i+1]){
            i--;
        }
        //finding the immediate largest element-j than the pivot-i
      if(i>=0){
        int j=n-1;
        while(arr[j]<=arr[i]){
            j--;
        }
        //swapping the elements if the i>0
        swap(arr, i, j);
      }
      //reversing the elements and this works even if the i is zero
      reverse(arr, i+1, n-1);
      return arr;
    }
    //function to swap
    public static void swap(int arr[],int a,int b){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
    //function to reverse
    public static void reverse(int arr[],int start,int end){
        while(start<end){
           swap(arr,start,end);
            start++;
            end--;
        }
    }
}
