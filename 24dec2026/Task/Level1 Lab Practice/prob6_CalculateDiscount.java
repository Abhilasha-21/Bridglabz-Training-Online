//Program to calculate discounted university fees.

class prob6_CalculateDiscount {
    public static void main(String[] args) {

        // Store university fee and discount percentage
        double fee = 125000;
        double discountPercent = 10;

        // Calculate discount amount
        double discount = fee * discountPercent / 100;

        // Calculate final discounted fee
        double discountedFee = fee - discount;

        // Display the result
        System.out.println("The discount amount is INR " + discount +
                " and final discounted fee is INR " +
                discountedFee);
    }
}
