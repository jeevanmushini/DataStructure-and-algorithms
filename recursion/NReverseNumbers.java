package recursion;

public class NReverseNumbers {
 public static void main(String[] args) {
    NReverseNumbers num=new NReverseNumbers();
    num.ReverseNumbers(5, 1);
 }  
 public void ReverseNumbers(int i,int n){
    if(i<=n){
        return;
    }
    System.out.println(i);
    ReverseNumbers(i-1, n);
 } 
}
