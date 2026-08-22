package POM;

public class CartItem {
    private String name;
    private String price;
    private String quantity;
    private String totalPrice;

    public CartItem(String name, String price, String quantity, String totalPrice) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    public String getQuantity() {
        return quantity;
    }

    public String getTotal() {
        return totalPrice;
    }
}
