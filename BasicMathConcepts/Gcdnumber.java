package BasicMathConcepts;

public class Gcdnumber {
    public static void main(String[] args) {
        int gcd=returngcd(8, 12,8);
        System.out.println(gcd);
    }

    public static int returngcd(int a,int b,int c){
      if(a%c==0 && b%c==0){
        return c;
      }
      else{
        return returngcd(a, b,c-1);
      }
    }
}
