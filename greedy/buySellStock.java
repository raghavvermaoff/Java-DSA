public class buySellStock {
    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;  // found new lower buy price
            } else {
                maxProfit = Math.max(maxProfit, price - minPrice);  // sell here
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        int[] prices1 = {7, 6, 4, 3, 1};
        int[] prices2 = {7, 1, 5, 3, 6, 4};
        System.out.println("Max Profit 1: " + maxProfit(prices1)); // Output: 0
        System.out.println("Max Profit 2: " + maxProfit(prices2)); // Output: 5
    }
}

