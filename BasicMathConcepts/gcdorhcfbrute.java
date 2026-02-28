package BasicMathConcepts;

public class gcdorhcfbrute {
    public static void main(String[] args) {
        gcdorhcfbrute hcf=new gcdorhcfbrute();
        System.out.println(hcf.gcf(20, 40));
    }

    public  int gcf(int n1,int n2){
        int gcd=0;
        for(int i=Math.min(n1,n2);i>0;i--){
            if(n1%i==0 && n2%i==0){
                gcd=i;
                break;
            }
        }
        return gcd;
    }
}
