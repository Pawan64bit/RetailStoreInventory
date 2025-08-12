package storedto;

import java.util.Date;

public class grocery extends Product {
    private Date expirationDate;
    private Double weightKg;


    public grocery(String productId, String productName, String category, double price, String status, Date expirationDate, Double weightKg) {
        super.productId = productId;
        super.productName = productName;
        super.category = category;
        super.price = price;
        super.status = status;
        this.expirationDate = expirationDate;
        this.weightKg = weightKg;
    }

    // return date and weight

}
