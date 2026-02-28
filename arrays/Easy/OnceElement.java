package arrays.Easy;
import java.util.HashMap;

public class OnceElement {
    public static void main(String[] args) {
        Integer[] arr={1,1,2,2,3,3,4,4,5};
        System.out.println(checkOnce(arr));
    }
    public static  Integer checkOnce(Integer arr[]){
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            hm.put(arr[i], hm.getOrDefault(arr[i],0)+1);
        }

        for(HashMap.Entry<Integer,Integer> entry:hm.entrySet()){
            if(entry.getValue()==1){
                return entry.getKey();
            }
        }
        return null;

    }
}
