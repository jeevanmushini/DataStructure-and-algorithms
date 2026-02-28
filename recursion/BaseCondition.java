package recursion;

public class BaseCondition {
    public static void main(String[] args) {
        BaseCondition condition=new BaseCondition();
        condition.function();
    }
    int count=0;
    public void function(){
        if(count==4) return;
        count++;
        System.out.println(count);
        function();
    }
}
