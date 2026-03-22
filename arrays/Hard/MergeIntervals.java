package arrays.Hard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {

    public static void main(String[] args) {
        int[][] intervals={{1,3},{2,6},{8,10},{15,18}};
        int[][] result=returnMergedIntervals(intervals);
        for(int arr[]:result){
            System.out.println(arr[0]+","+arr[1]);
        }
    }

    public static int[][] returnMergedIntervals(int[][] intervals){
        List<int[]> mergedIntervals=new ArrayList<>();
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        for(int[] interval:intervals){
            if(mergedIntervals.isEmpty() || mergedIntervals.getLast()[1]<interval[0]){
                mergedIntervals.add(interval);
            }
            else{
                mergedIntervals.getLast()[1]=Math.max(mergedIntervals.getLast()[1],interval[1]);
            }
        }
        return mergedIntervals.toArray(new int[mergedIntervals.size()][]);
    }

}
