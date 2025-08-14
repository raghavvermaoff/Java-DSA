// public class stocks {
//     public static int byAndSell(int prices[]){
//         int buyPrice=Integer.MAX_VALUE;
//         int maxProfit=0;
        
//         for (int i = 0; i < prices.length; i++) {
//             if(buyPrice < prices[i]){ //profit
//                 int profit = prices[i] - buyPrice; // today's profit
//                 maxProfit=Math.max(maxProfit, profit);
//             }else{
//                 buyPrice=prices[i];
//             }            
//         }
//         return maxProfit; 
//     }
        
    
//     public static void main(String[] args) {
//         int prices[]={7,1,5,3,6,4};
//         System.out.println(byAndSell(prices));
//     }
// }


public class stocks {
    public static int byAndSell(int prices[]){
        int buyPrice=prices[0];
        int maxProfit=0;
        
        for (int i = 0; i < prices.length; i++) {
            buyPrice=Math.min(buyPrice, prices[i]);
            int profit=prices[i]-buyPrice;
            maxProfit = Math.max(maxProfit, profit);            
        }
        System.out.println(buyPrice);
        return maxProfit; 
    }
        
    
    public static void main(String[] args) {
        int prices[]={7,6,4,3,1};
        System.out.println(byAndSell(prices));
    }
}