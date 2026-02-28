 package recursion;
 public class PrintName{
    public static void main(String[] args) {
        PrintName name=new PrintName();
        name.print("jeevan");
    }

    int count=0;
    public void print(String name){
        if(count==5){
            return;
        }
        System.out.println(name);
        count++;
        print(name);

    }
 }