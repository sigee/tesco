package hu.sigee.cart;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Cart {
    List<CartItem> items = new ArrayList<>();

    public void addItem(CartItem item) {
        items.add(item);
    }
}
