package lab9;

public class Main {

    public static void main(String[] args) {
        System.out.println("===== LAB 9 : SOLID and Design Patterns, Variant 8 =====");

        Product phone = new BasicProduct("Smartphone", 12000);
        Product laptop = new BasicProduct("Laptop", 30000);
        Product headphones = new BasicProduct("Headphones", 2500);

        Product phoneWithDiscount = new DiscountDecorator(phone, 10);
        Product laptopWithBonus = new BonusDecorator(laptop, 2000);
        Product headphonesWithDiscountAndBonus = new BonusDecorator(
                new DiscountDecorator(headphones, 15),
                200
        );

        showProduct(phone);
        showProduct(phoneWithDiscount);
        showProduct(laptop);
        showProduct(laptopWithBonus);
        showProduct(headphones);
        showProduct(headphonesWithDiscountAndBonus);

        System.out.println("===== Program finished =====");
    }

    public static void showProduct(Product product) {
        System.out.println();
        System.out.println("Product: " + product.getName());
        System.out.println("Final price: " + product.getPrice());
    }
}