public class prob1_StockMaxProfit {
    public static void main(String[] args) {

        int[] prices = {70, 15, 50, 30, 65, 40};

        int minPrice = prices[0];

        int maxProfit = 0;

        int buyPrice = 0;
        int sellPrice = 0;

        for (int i = 1; i < prices.length; i++) {

            int currentProfit = prices[i] - minPrice;

            if (currentProfit > maxProfit) {
                maxProfit = currentProfit;
                buyPrice = minPrice;
                sellPrice = prices[i];
            }

            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
        }

        System.out.println("Best Trade Profit: Rs " + maxProfit);

        if (maxProfit > 0) {
            System.out.println("Buy @ Rs " + buyPrice);
            System.out.println("Sell @ Rs " + sellPrice);
        } else {
            System.out.println("No profitable trade possible.");
        }
    }
}
