package strings;

import java.util.Scanner;

public class ChangeOwels {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter the string:"); 
       String input=sc.nextLine();
       System.out.println(change(input));
    }
    public static String change(String str){
        StringBuilder answer=new StringBuilder();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                answer.append('#');
            }
            else{
                answer.append(ch);
            }
        }
        return answer.toString();
    }
}
