package arrays.Medium;

public class RotateMatrixNintey {
    public static void main(String[] args) {
     int arr[][]={
        {1,2,3,4},
        {5,6,7,8},
        {9,10,11,12},
        {13,14,15,16}
    };
    rotate(arr);
    for(int[]row:arr){
        for(int val:row){
            System.out.print(val+" ");
        }
        System.out.println();
    }   
    }
    public static void rotate(int[][] arr){
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr[0].length;j++){
                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }

        for(int i=0;i<arr.length;i++){
            int left=0,right=arr[0].length-1;
            while(left<right){
                int temp=arr[i][left];
                arr[i][left]=arr[i][right];
                arr[i][right]=temp;
                left++;
                right--;
            }
        }
    }
}
