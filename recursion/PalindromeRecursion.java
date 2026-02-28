package recursion;

import java.util.Scanner;

public class PalindromeRecursion {

    public static void main(String[] args) {
        PalindromeRecursion rec=new PalindromeRecursion();
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the string: ");
        String str=sc.nextLine();
        System.out.println(rec.palindrome(str, 0));
        
    }

    public boolean palindrome(String s,int i){
        if(i>=s.length()/2){
            return true;
        }
        if(!same(s.charAt(i),s.charAt(s.length()-i-1))){
            return false;
        }
        return palindrome(s, i+1);
    }

    public boolean same(char a,char b){
        if(a==b){
            return true;
        }
        else{
            return false;
        }
        }

    public String cleanstring(String s){
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
        if(Character.isLetterOrDigit(ch)){
            sb.append(Character.toLowerCase(ch));
        }
        }
        return sb.toString();
    }
    }
    

