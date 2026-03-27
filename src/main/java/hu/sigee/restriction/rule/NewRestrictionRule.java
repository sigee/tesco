package hu.sigee.restriction.rule;

import hu.sigee.cart.Cart;
import hu.sigee.cart.CartItem;
import hu.sigee.restriction.RestrictionStatus;

public class NewRestrictionRule {

    private final String category;
    private final int quantity;
    private final RestrictionScope scope;

    public NewRestrictionRule(RestrictionScope scope, int quantity) {
        this(scope, quantity, null);
    }

    public NewRestrictionRule(RestrictionScope scope, int quantity, String category) {
        this.scope = scope;
        this.quantity = quantity;
        this.category = category;
    }

    public RestrictionStatus check(Cart cart) {
        int cartScopedQuantity = 0;
        for (CartItem item : cart.getItems()) {
            if (category == null || item.getCategory().equals(category)) {
                cartScopedQuantity += item.getQuantity();
                if (scope == RestrictionScope.ITEM && item.getQuantity() > quantity) {
                    return RestrictionStatus.BREACHED;
                }
                if (scope == RestrictionScope.CART && cartScopedQuantity > quantity) {
                    return RestrictionStatus.BREACHED;
                }
            }
        }
        return RestrictionStatus.MET;
    }
}
