package oopsProjects;
import java.util.*;
class Product {
    private final  String productName;
    private final  double basePrice;
    public Product( String name,double basePrice){
        if (basePrice < 0) {
            throw new IllegalArgumentException("Base price cannot be negative!");
        }
        this.productName=name;
        this.basePrice=basePrice;
    
}


public String getProductName() {
    return productName;
}
public double getBasePrice() {
    return basePrice;
}

}




class PercentDiscount implements Discount{
    private final double percent;

    public PercentDiscount(double percent){
        if(percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Percent discount Should Not Exceed 100% and Should Not Be Negative!");
        }
        this.percent=percent;
    }
    @Override
    public double applyDiscount(double price){
        return price*(percent/100);
    }
}





class FlatRateDiscount implements Discount {
    private final double couponAmount;
    public FlatRateDiscount(double couponAmount){
        if(couponAmount < 0) {
            throw new IllegalArgumentException("Coupon amount cannot be negative!");
        }
        this.couponAmount=couponAmount;
    }
    @Override
    public double applyDiscount(double price){
            if(couponAmount > price) {
            return price; // Ensure discount does not exceed the price
            }
        return couponAmount;
    }
}



class DiscountCaluculator{
    public double calculateFinalPrice(Product product,Discount discount){
        double basePrice=product.getBasePrice();
        double discountAmount=discount.applyDiscount(basePrice);
        double finalPrice=basePrice-discountAmount;
        return finalPrice;
    }
}

public class Ecommerce  {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter product name:");
    String name=sc.nextLine();
    System.out.println("Enter base price:");
    double price=sc.nextDouble();
    
    Product product1 = new Product(name, price );
    DiscountCaluculator calculator = new DiscountCaluculator();
    double finalPricePercent = calculator.calculateFinalPrice(product1,new PercentDiscount(10));
    double finalPriceFlat = calculator.calculateFinalPrice(product1,new FlatRateDiscount(20));

    System.out.println("Final price with percent discount: " + finalPricePercent);
    System.out.println("Final price with flat rate discount: " + finalPriceFlat);

     sc.close();      
    }
}
