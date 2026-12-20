package homework5;

public class Product {
    private String productName;
    private double price;
    private String productCode;

    public Product(String productName, double price, String productCode) {
        this.productName = productName;
        this.price = price;
        this.productCode = productCode;
    }

    public Product() {
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public double calculateDiscount(){
        return price * 0.10;
    }

}
