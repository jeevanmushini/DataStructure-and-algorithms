package recursion;

public class Nnumbers {
    public static void main(String[] args) {
        Nnumbers num=new Nnumbers();
        num.numbers(1, 5);
    }

    public void numbers(int i,int n){
        if(i>n){
            return;
        }
        System.out.println(i);
        numbers(i+1, n);
    }
    
}
