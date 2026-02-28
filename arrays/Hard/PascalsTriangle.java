package arrays.Hard;

import java.util.ArrayList;

public class PascalsTriangle {
    public static void main(String[] args) {
        ArrayList<ArrayList<Long>> result=generatePascal(5);
        System.out.println(result);
    }
    
    public static ArrayList<ArrayList<Long>>  generatePascal(int rows){
        ArrayList<ArrayList<Long>> pascal=new ArrayList<>();
        for(int r=1;r<=rows;r++){
            pascal.add(genrateRow(r));
        }
        return pascal;
    }

    public static ArrayList<Long> genrateRow(int rows){
        long ans=1;
        ArrayList<Long> row=new ArrayList<>();
        row.add(ans);
        for(int col=1;col<rows;col++){
            ans=ans*(rows-col);
            ans=ans/col;
            row.add(ans);
        }
        return row;
    }
}
