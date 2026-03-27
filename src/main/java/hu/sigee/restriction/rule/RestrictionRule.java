package hu.sigee.restriction.rule;

import hu.sigee.cart.Cart;
import hu.sigee.restriction.RestrictionStatus;

public interface RestrictionRule {

    RestrictionStatus check(Cart cart);
}
