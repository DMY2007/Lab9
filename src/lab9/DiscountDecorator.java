package lab9;

public class DiscountDecorator extends ProductDecorator {
    private double percent;

    public DiscountDecorator(Product product, double percent) {
        super(product);
        this.percent = percent;
    }

    @Override
    public String getName() {
        return product.getName() + " with discount";
    }

    @Override
    public double getPrice() {
        return product.getPrice() - product.getPrice() * percent / 100;
    }
}