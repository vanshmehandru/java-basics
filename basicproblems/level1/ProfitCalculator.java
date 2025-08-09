public class ProfitCalculator {
    public static void main(String[] args) {
    // Given values
    int costPrice = 129; int sellingPrice = 191;
    
    // Calculating profit and profit percentage 
    int profit = sellingPrice - costPrice;
    double profitPercentage = (profit / (double) costPrice) * 100;
    
    // Displaying the results
    System.out.println("The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice);
    System.out.println("The Profit is INR " + profit + " and the Profit Percentage is " + profitPercentage + "%");
    }
    }
    