package arrays.Easy;
import java.util.HashSet;

public class DuplicateElementWithSet {
    public static void main(String[] args) {
        int arr[]={1,1,2,3,4,5,};
        System.out.println(checkDuplicate(arr));
    }
    public static int checkDuplicate(int arr[]){
        HashSet<Integer> hs=new HashSet<>();
        for(int i:arr){
            if(!hs.add(i)){
                return i;
            }
        }
        return -1;
    }
}
