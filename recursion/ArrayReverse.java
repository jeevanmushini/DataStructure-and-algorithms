package recursion;
public class ArrayReverse {
    
    public static void main(String[] args) {
        int arr[]={1,7,3,4,5};
        ArrayReverse reverse=new ArrayReverse();
        reverse.reverse(arr,0);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }

    public void reverse(int arr[],int i){
         if(i>=(arr.length/2)){
            return;
         }
         swap(arr, i, arr.length-i-1);
         reverse(arr, i+1);
    }

    public void swap(int arr[],int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
         arr[j]=temp;
    }
}
