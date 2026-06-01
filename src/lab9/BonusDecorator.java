package lab9;

public class BonusDecorator extends ProductDecorator {
    private double bonus;

    public BonusDecorator(Product product, double bonus) {
        super(product);
        this.bonus = bonus;
    }

    @Override
    public String getName() {
        return product.getName() + " with bonus";
    }

    @Override
    public double getPrice() {
        return product.getPrice() - bonus;
    }
}