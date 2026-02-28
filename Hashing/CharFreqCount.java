package Hashing;

import java.util.Scanner;

public class CharFreqCount {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        CharFreqCount freq=new CharFreqCount();
        System.out.print("Enter the string: ");
        String str=sc.nextLine();
        int result[]=freq.frequency(str);
        for(int i=0;i<result.length;i++){
            System.out.println((char)('a'+i)+" - > "+result[i]);
        }
    }

    public int[] frequency(String str){
        int hash[]=new int[26];
        for(int i=0;i<str.length();i++){
            int index=str.charAt(i)-'a';
            hash[index]++;
        }
        return hash;
    }
}
