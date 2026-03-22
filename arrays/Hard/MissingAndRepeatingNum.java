package arrays.Hard;

public class MissingAndRepeatingNum {
    public static void main(String[] args) {
        int arr[]={3,5,4,1,1};
        int result[]=returnMissingAndRepeating(arr);
        System.out.print(result[0]+" "+result[1]);
    }
    public static int[] returnMissingAndRepeating(int arr[]){
        int n=arr.length;
        long s1=0;
        long s2=0;
        for(int i=0;i<n;i++){
            s1+=(long)arr[i];
            s2+=(long)arr[i]*arr[i];
        }
        long sN=(n*(n+1))/2;
        long s2N=(n*(n+1)*(2*n+1))/6;
        long val1=s1-sN;
        long val2=s2-s2N;
        val2=val2/val1;
        long x=(val1+val2)/2;
        long y=x-val1;

        return new int[]{(int)x,(int)y};

    }
}
