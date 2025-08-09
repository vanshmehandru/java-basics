public class DiscountCalculator {
    public static void main(String[] args) {
    // Given values 
    int fee = 125000;
     
    int discountPercent = 10;
    
    
    // Calculating discount amount
    double discountAmount = (fee * discountPercent) / 100.0; double finalFee = fee - discountAmount;
    
    // Displaying the results
    System.out.println("The discount amount is INR " + discountAmount + " and final discounted fee is INR " + finalFee);
    }
    }
    
    
    