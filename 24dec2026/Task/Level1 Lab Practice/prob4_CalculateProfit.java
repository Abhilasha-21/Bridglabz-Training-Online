//Program to calculate profit and profit percentage.

class prob4_CalculateProfit {
    public static void main(String[] args) {

        // Store cost price and selling price
        double costPrice = 129;
        double sellingPrice = 191;

        // Calculate profit
        double profit = sellingPrice - costPrice;

        // Calculate profit percentage
        double profitPercentage = profit / costPrice * 100;

        // Display the result using a single print statement
        System.out.println("The Cost Price is INR " + costPrice +
                " and Selling Price is INR " + sellingPrice +
                "\nThe Profit is INR " + profit +
                " and the Profit Percentage is " +
                profitPercentage + "%");
    }
}
