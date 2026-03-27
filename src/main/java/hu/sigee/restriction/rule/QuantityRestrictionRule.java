package hu.sigee.restriction.rule;

import hu.sigee.cart.Cart;
import hu.sigee.cart.CartItem;
import hu.sigee.restriction.RestrictionStatus;

public class QuantityRestrictionRule implements RestrictionRule {

    private int maxNumber;

    public QuantityRestrictionRule(int number) {
        this.maxNumber = number;
    }

    public RestrictionStatus check(Cart cart) {
        for (CartItem item: cart.getItems()) {
            if (item.getQuantity() >= maxNumber) {
                return RestrictionStatus.BREACHED;
            }
        }
        return RestrictionStatus.MET;
    }
}
