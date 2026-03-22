package arrays.Hard;

import java.util.ArrayList;

public class MajorityElementTwo {
    public static void main(String[] args) {
     int arr[]={3,3,3,3,2,2,2,2,1};
     ArrayList<Integer> output=returnMajorityElementTwo(arr);
     System.out.println(output);   
    }

    public static ArrayList<Integer> returnMajorityElementTwo(int arr[]){
        ArrayList<Integer> result=new ArrayList<>();
        int n=arr.length;
        int el1=0,el2=0;
        int cnt1=0,cnt2=0;

        for(int i=0;i<n;i++){
            if(cnt1==0 && arr[i]!=el2){
                el1=arr[i];
                cnt1=1;
            }
            else if(cnt2==0 && arr[i]!=el1){
                el2=arr[i];
                cnt2=1;
            }
            else if(arr[i]==el1){
                cnt1++;
            }
            else if(arr[i]==el2){
                cnt2++;
            }
            else{
                cnt1--;
                cnt2--;
            }
        }
        cnt1=0;
        cnt2=0;
        for(int i=0;i<n;i++){
            if(arr[i]==el1) cnt1++;
            else if(arr[i]==el2) cnt2++;
            else continue;
        }
        int min=n/3;
        if(cnt1>min){
            result.add(el1);
        }
        if(cnt2>min){
            result.add(el2);
        }
        return result;
    }
}
