package arrays.Easy;
public class OnceElementOptimized {
 public static void main(String[] args) {
    int arr[]={1,2,2,3,3,4,4,5,5};
    System.out.println(checkOnce(arr));
 }
 public static int checkOnce(int arr[]){
    int max=Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
        if(arr[i]>max){
            max=arr[i];
        }
    }
    int hasharr[]=new int[max+1];
    for(int i=0;i<arr.length;i++){
        hasharr[arr[i]]++;
    }
    for(int i=0;i<hasharr.length;i++){
        if(hasharr[i]==1){
            return i;
        }
    }
    return -1;
 }   
}
