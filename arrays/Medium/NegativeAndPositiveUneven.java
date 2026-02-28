//This solution is used when there are unequal number of positive and negatives in the array
package arrays.Medium;

import java.util.ArrayList;

public class NegativeAndPositiveUneven {
    public static void main(String[] args) {
        int arr[]={3,2,1,-2,-1};
        int result[]=solveNegativesAndPositives(arr);
        for(int i:result){
            System.out.print(i+" ");
        }
    }
    //function to solve the problem
    public static int[] solveNegativesAndPositives(int arr[]){

        //Helper arrays to store negatives and positives
        ArrayList<Integer> negatives=new ArrayList<>();
        ArrayList<Integer> positives=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            //if the element is negative it means it will be less than 0 and we will add it in the negative list
            if(arr[i]<0){
                negatives.add(arr[i]);
            }
            //if the element is positive it means it will be greater than 0 and we will add it in the positive list
            else{
                positives.add(arr[i]);
            }
        }
        //Now we compare the sizes of the both lists to know whether the  positives are more or negatives or more
        //case-1 if the negatives are smaller than positives
        if(negatives.size()<positives.size()){
            for(int i=0;i<negatives.size();i++){
                arr[2*i]=positives.get(i);
                arr[2*i+1]=negatives.get(i);
            }
            //we continue from the double of size of the negative array since we store same length of positives too
            int index=2*negatives.size();
            for(int i=negatives.size();i<positives.size();i++){
                arr[index++]=positives.get(i);
            }

        }
        //case-2 if the positives are lesser than the negatives
        else{
            for(int i=0;i<positives.size();i++){
                arr[2*i]=positives.get(i);
                arr[2*i+1]=negatives.get(i);
            }
            int index=2*positives.size();
            for(int i=positives.size();i<negatives.size();i++){
                arr[index++]=negatives.get(i);
            }
        }
        return arr;
    }
}
