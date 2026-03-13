package example;

public class Sneaker {
    private String feature;
    private long price;

    public Sneaker(String feature, long price) {
        this.feature = feature;
        this.price = price;
    }

    public String getFeature() {
        return feature;
    }

    public long getPrice() {
        return price;
    }
}