package arrays.Hard;

public class MergeSortedArrays {
public static void main(String[] args) {
int arr1[]={1,2,3,0,0,0};
int arr2[]={2,5,6};
int m=3;
int n=3;
mergeSortedArrays(arr1, arr2, m, n);

for(int i:arr1){
    System.out.print(i+" ");
}
}

public static void mergeSortedArrays(int arr1[],int arr2[],int m,int n){
    int p1=m-1;
    int p2=n-1;
    int i=m+n-1;
    while(p2>=0){
        if(p2>=0 && arr2[p2]>arr1[p1]){
            arr1[i--]=arr2[p2--];
        }
        else{
            arr1[i--]=arr1[p1--];
        }
    } 

}

}


