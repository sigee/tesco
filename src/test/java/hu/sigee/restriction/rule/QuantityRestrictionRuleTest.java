package hu.sigee.restriction.rule;

import hu.sigee.cart.Cart;
import hu.sigee.cart.CartItem;
import hu.sigee.restriction.RestrictionStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class QuantityRestrictionRuleTest {


    @Test
    void testRestrictionReturnsMetWhenNoItemsWithMoreThanGiveQuantity() {
        QuantityRestrictionRule rule = new QuantityRestrictionRule(5);
        Cart cart = new Cart();
        CartItem item = new CartItem(1, "category", 1);
        cart.addItem(item);
        RestrictionStatus status =  rule.check(cart);
        Assertions.assertEquals(RestrictionStatus.MET, status);
    }

    @Test
    void testRestrictionReturnsBreachedWhenThereIsItemWithMoreThanAllowedQuantity() {
        QuantityRestrictionRule rule = new QuantityRestrictionRule(5);
        Cart cart = new Cart();
        CartItem item = new CartItem(1, "category", 6);
        cart.addItem(item);
        RestrictionStatus status =  rule.check(cart);
        Assertions.assertEquals(RestrictionStatus.BREACHED, status);
    }
}