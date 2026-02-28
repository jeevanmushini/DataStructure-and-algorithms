package BasicMathConcepts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class DivisorsOfANum {
 public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    ArrayList<Integer> arrayList=new ArrayList<>();
    System.out.print("enter the number:");
    Integer num=sc.nextInt();
    for(Integer i=1;i<Math.sqrt(num);i++){
        if(num%i==0){
            arrayList.add(i);
            if(num/i!=i){
                arrayList.add(num/i);
            }
        }
    }
    Collections.sort(arrayList);;
    System.out.println(arrayList);
 }   
}
