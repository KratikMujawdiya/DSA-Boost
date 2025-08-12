package Array;

public class Q25 {
    public static int maxProfit(int[] prices) {

        //-------------->Brute force approach

        /* int profit,maxProfit=0;
        for(int i=0; i<prices.length; i++){
            profit=0;
            for(int j=i+1; j<prices.length; j++){
                if(prices[j]>prices[i]){
                    profit=prices[j]-prices[i];
                    maxProfit=Math.max(maxProfit,profit);
                }
            }
        }
        return maxProfit;*/

        //Time Complexity=O(N2)
        //Space Complexity=O(1)

        //--------------->Optimized approach

        int buyPrice=Integer.MAX_VALUE;
        int profit=0,maxProfit=0;
        for(int i=0; i<prices.length; i++){
            if(buyPrice<prices[i]){
                profit=prices[i]-buyPrice;
                maxProfit=Math.max(maxProfit,profit);
            }else{
                buyPrice=prices[i];
            }
        }
        return maxProfit;

        //Time Complexity=O(N)
        //Space Complexity=O(1)
    }
    public static void main(String[] args) {
        int arr[]={7,1,5,3,6,4};//5;//{7,6,4,3,1};//0//{7,1,5,3,6,4}//5;
        int ans=maxProfit(arr);
        System.out.println(ans);
    }
}
