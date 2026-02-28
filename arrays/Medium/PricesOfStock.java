package arrays.Medium;

public class PricesOfStock {
    public static void main(String[] args) {
        int arr[]={7,1,5,3,6,4};
        int profit=checkProfit(arr);
        System.out.println(profit);
    }
    public static int checkProfit(int arr[]){
        int lowest=Integer.MAX_VALUE;
        int profit=0;
        for(int price:arr){
            if(price<lowest) lowest=price;
            else profit=Math.max(profit,price-lowest);
        }
        return profit;
    }
}
