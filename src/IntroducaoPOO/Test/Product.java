package IntroducaoPOO.Test;

public class Product {
    private String name;
    private double price;
    private int quantity;


    public void AddProducts(int quantity) {
        this.quantity +=  + quantity;
    }

    public void RemoveProducts (int quantity) {
        this.quantity = this.quantity - quantity;
    }

    public double totalValueInStock() {
        return price * quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
