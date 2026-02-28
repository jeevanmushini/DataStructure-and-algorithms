package arrays.Easy;

public class missingElement {
    public static void main(String[] args) {
        
    }
    public static int missing(int arr[]){
      int n=arr.length+1;
      int sum1=(n*(n+1))/2;
      int sum2=0;
      for(int i=0;i<n;i++){
        sum2+=arr[i];
      }
      if(sum1!=sum2){
        return sum1-sum2;
      }
      return -1;
    }
}
