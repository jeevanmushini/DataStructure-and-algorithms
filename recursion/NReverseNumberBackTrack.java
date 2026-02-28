package recursion;

public class NReverseNumberBackTrack {
    public static void main(String[] args) {
        NReverseNumberBackTrack track=new NReverseNumberBackTrack();
        track.BackTrackReverse(1, 5);
    }

    public void BackTrackReverse(int i,int n){
        if(i>n){
            return;
        }
        BackTrackReverse(i+1, n);
        System.out.println(i);

    }
    
}
