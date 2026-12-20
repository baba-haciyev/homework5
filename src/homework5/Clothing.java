package homework5;

public class Clothing extends Product {
    private String size;
    private String material;


    public Clothing(String productName, double price, String productCode, String size, String material) {
        super(productName, price, productCode);
        this.size = size;
        this.material = material;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.15;
    }
}
