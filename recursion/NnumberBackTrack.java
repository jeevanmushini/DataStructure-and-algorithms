package recursion;

public class NnumberBackTrack {

    public static void main(String[] args) {
        NnumberBackTrack backTrack=new NnumberBackTrack();
        backTrack.BackTrack(5, 1);
    }

    public void BackTrack(int i,int n){
        if(i<n){
            return;
        }
        BackTrack(i-1, n);
        System.out.println(i);
    }
}
