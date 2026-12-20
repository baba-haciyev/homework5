package homework5;

public class Electronics extends Product {
    private int warranty;


    public Electronics(String productName, String productCode, double price, int warranty) {
        super(productName, price, productCode);
        this.warranty = warranty;
    }

    public int getWarranty() {
        return warranty;
    }

    public void setWarranty(int warranty) {
        this.warranty = warranty;
    }
}
