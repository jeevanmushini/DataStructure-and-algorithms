package arrays.Easy;

import java.util.ArrayList;

public class uninoOfArrays {
    public static void main(String[] args) {
     Integer[] arr1={1,2,3,4,5};
     Integer[] arr2={1,2,3,4,5,6};
     Integer[] result=union(arr1,arr2);
     for(int i:result){
        System.out.print(i+" ");
     }   
    }
    public static Integer[] union(Integer[] arr1,Integer[] arr2){
        int n1=arr1.length;
        int n2=arr2.length;
        int i=0;
        int j=0;
        ArrayList<Integer> al=new ArrayList<>();
        while(i<n1 && j<n2){
            if(arr1[i]<arr2[j]){
            if(i==0 || al.getLast()!=arr1[i]){
                al.add(arr1[i]);
            }
            i++;
            }
           else if(arr2[j]<arr1[i]){
                if(j==0 || al.getLast()!=arr2[j]){
                    al.add(arr2[j]);
                }
                j++;
            }
            else{
                if(al.isEmpty() || al.getLast()!=arr1[i]){
                al.add(arr1[i]);
                }
                i++;
                j++;
            }
        }
        while(i<n1){
            if(al.getLast()!=arr1[i]){
            al.add(arr1[i]);
            i++;
        }
    }
        while(j<n2){
            if(al.getLast()!=arr2[j]){
            al.add(arr2[j]);
            j++;
        }
    }
        return al.toArray(new Integer[0]);
    }
}
