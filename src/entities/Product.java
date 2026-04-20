package entities;

public class Product {

    private String name;
    private double price;
    private int quantity;
    private String section;
    private int id;


    public Product() {

    }

    public Product(String name, double price, int quantity, String section, int id) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.section = section;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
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


    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Product: " + "name: " + name + ", price: " + price + ", quantity: " + quantity + ", sectioion: " + section;
    }
}
