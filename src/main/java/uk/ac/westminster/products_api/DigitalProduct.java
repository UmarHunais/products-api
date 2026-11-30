package uk.ac.westminster.products_api;

public class DigitalProduct extends Product {

    private double fileSizeMB;
    private String downloadUrl;
    private double discountedPrice;

    public DigitalProduct(){}

    public DigitalProduct(Long id, String name, double price, double fileSizeMB, String downloadUrl) {
        super(id, name, price);
        this.downloadUrl = downloadUrl;
        this.fileSizeMB = fileSizeMB;
        this.discountedPrice = price; // Ensures original price is preserved before/if discount is rejected
    }

    @Override
    public void applyDiscount(double rate) {
        if (rate < 0 || rate > 0.20) {
            throw new IllegalArgumentException("Discount must be between 0 and 20%");
        }
        discountedPrice = getPrice() * (1 - rate);
    }

    public String getdownloadUrl(){
        return downloadUrl;
    }

    public double getFileSizeMB(){
        return fileSizeMB;
    }

    public void setdownloadUrl(String downloadUrl){
        this.downloadUrl = downloadUrl;
    }

    public void setFileSizeMB(double fileSizeMB){
        this.fileSizeMB = fileSizeMB;
    }

    @Override
    public String getSummary(){
        return getName() + " " + getPrice() + " " + getdownloadUrl();
    }



    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }
}