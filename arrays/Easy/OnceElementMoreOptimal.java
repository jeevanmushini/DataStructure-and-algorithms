package arrays.Easy;
public class OnceElementMoreOptimal {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,2,3,4,5};
        System.out.println(checkOnce(arr));
    }
    public static int checkOnce(int arr[]){
        int xor=0;
        for(int i=0;i<arr.length;i++){
            xor=xor^arr[i];
        }
        return xor;
    }
}
