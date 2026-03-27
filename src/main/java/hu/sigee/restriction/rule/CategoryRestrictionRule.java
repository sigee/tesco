package hu.sigee.restriction.rule;

import hu.sigee.cart.Cart;
import hu.sigee.cart.CartItem;
import hu.sigee.restriction.RestrictionStatus;

public class CategoryRestrictionRule implements RestrictionRule {

    private String category;
    private int maxQuantity;

    public CategoryRestrictionRule(String category, int quantity) {
        this.category = category;
        this.maxQuantity = quantity;
    }

    public RestrictionStatus check(Cart cart) {
        int number = 0;
        for (CartItem item: cart.getItems()) {
            if (item.getCategory().equals(this.category)) {
                number += item.getQuantity();
            }
        }
        if (number >= this.maxQuantity) {
            return RestrictionStatus.BREACHED;

        }
        return RestrictionStatus.MET;
    }
}
