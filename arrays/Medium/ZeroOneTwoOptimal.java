package arrays.Medium;

public class ZeroOneTwoOptimal {
    public static void main(String[] args) {
        int arr[]={0,1,2,0,1,2,0,1,2};
        int[] result=DutchNationalFlag(arr);
        for(int i:result){
            System.out.print(i+" ");
        }

    }
    public static int[] DutchNationalFlag(int arr[]){
        int start=0;
        int mid=0;
        int end=arr.length-1;
        while(mid<=end){
            switch(arr[mid]){
                case 0:
                    swap(arr,mid,start);
                    mid++;
                    start++;
                    break;
                case 1:
                    mid++;
                    break;
                case 2:
                    swap(arr,mid,end);
                    end--;
            }
        }
        return arr;
    }
    public static void swap(int arr[],int a,int b){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }

}
