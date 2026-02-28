package arrays.Medium;

public class ZeroOneTwoArray {
    public static void main(String[] args) {
        int arr[]={0,1,2,0,1,2,0,1,2};
        int result[]=solveZeroOneTwo(arr);
        for(int i : result){
            System.out.print(i+" ");
        }

    }

    public static int[] solveZeroOneTwo(int arr[]){
        int index=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                int temp=arr[i];
                arr[i]=arr[index];
                arr[index]=temp;
                index++;
            }
        }
        index=arr.length-1;
        for(int j=arr.length-1;j>=0;j--){
            if(arr[j]==2){
                int temp=arr[j];
                arr[j]=arr[index];
                arr[index]=temp;
                index--;
            }
        }
        return arr;
    }
}
