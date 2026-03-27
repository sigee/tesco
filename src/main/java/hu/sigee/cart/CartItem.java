package hu.sigee.cart;

import lombok.Data;

@Data
public class CartItem {
    private int productId;
    private String category;
    private int quantity;

    public CartItem(int id, String category, int quantity) {
        this.productId = id;
        this.category = category;
        this.quantity = quantity;
    }
}
