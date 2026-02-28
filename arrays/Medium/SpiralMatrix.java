package arrays.Medium;

import java.util.ArrayList;

public class SpiralMatrix {
    public static void main(String[] args) {

        int[][]arr ={
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };

        ArrayList<Integer> result=Sprial(arr);
        System.out.println(result);
        
    }
    public static ArrayList<Integer> Sprial(int[][] arr){
        int n=arr.length;
        int m=arr[0].length;
        //pointers for describing the boundaries
        int top=0,bottom=n-1,left=0,right=m-1;
        
        //List for storing the spiral elements
        ArrayList<Integer> ans=new ArrayList<>();

        while(top<=bottom && left<=right){

            //Travelling right
            for(int i=left;i<=right;i++){
                ans.add(arr[top][i]);
            }
            top++;

            //Travelling bottom
            for(int i=top;i<=bottom;i++){
                ans.add(arr[i][right]);
            }
            right--;

            //Travelling left
            if(top<=bottom){
            for(int i=right;i>=left;i--){
                ans.add(arr[bottom][i]);
            }
        }
            bottom--;
        

            //Travelling top
            if(left<=right){
            for(int i=bottom;i>=top;i--){
                ans.add(arr[i][left]);
            }
        }
             left++;   
        
        }

        return ans;
    }
}
