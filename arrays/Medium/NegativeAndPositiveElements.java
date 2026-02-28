package arrays.Medium;

public class NegativeAndPositiveElements {
    public static void main(String[] args) {
        int arr[]={3,1,-2,-5,2,-4};
        int ans[]=ArrangeNegativesAndPositives(arr);
        for(int i:ans){
            System.out.print(i+" ");
        }
    }
    public static int[] ArrangeNegativesAndPositives(int arr[]){
       int[] result=new int[arr.length];
       int posindex=0;
       int negindex=1;
       for(int i=0;i<arr.length;i++){
        if(arr[i]<0){
            result[negindex]=arr[i];
            negindex+=2;
        }
        else{
            result[posindex]=arr[i];
            posindex+=2;
        }
       }
       return result;
    }
}
