package prefixsum;

public class SumRange {
 
    public static void main(String[] args) {
     
        int[] arr={3,1,4,2,5};

        int query1=returnSum(arr, 0, 2);
        int query2=returnSum(arr, 1, 3);
        int query3=returnSum(arr, 2, 4);
        
        System.out.println(query1+" "+query2+" "+query3);
    }

    public static int returnSum(int arr[],int L,int R){

        //creating the prefix array
        int[] prefix=new int[arr.length];

        prefix[0]=arr[0];

        for(int i=1;i<arr.length;i++){
            //adding the elements into the prefixsum array
            prefix[i]=prefix[i-1]+arr[i];
        }

        if(L==0){
            return prefix[R];
        }
        else{
            return prefix[R]-prefix[L-1];
        }

    }

}
