package arrays.Medium;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

public class LongestConsequtiveSequence {
    public static void main(String[] args) {
        int arr[]={102,4,100,1,101,3,2,1,1};
        System.out.println(findLongestConsequtiveSequence(arr));
    }
    public static int findLongestConsequtiveSequence(int arr[]){
        HashSet<Integer> hs=new HashSet<>();
        for(int i:arr){
            hs.add(i);
        }
        int longest=1;
        for(int i:hs){
            //checking if the element has the immediately smallest element if so then we dont start with it
            if(!hs.contains(i-1)){
                int current=i;
                int count=1;
                //the loop runs until it has the immediately next element
                while(hs.contains(current+1)){
                    current++;
                    count++;
                }
                longest=Math.max(longest,count);
            }
        }
        return longest;
    }
    
}
