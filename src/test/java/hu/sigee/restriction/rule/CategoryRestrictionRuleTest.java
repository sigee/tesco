package hu.sigee.restriction.rule;

import hu.sigee.cart.Cart;
import hu.sigee.cart.CartItem;
import hu.sigee.restriction.RestrictionStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CategoryRestrictionRuleTest {

    @Test
    void testHappyPath() {
        CategoryRestrictionRule rule = new CategoryRestrictionRule("paracetamol", 5);
        Cart cart = new Cart();
        CartItem item = new CartItem(1, "paracetamol", 1);
        cart.addItem(item);
        RestrictionStatus status =  rule.check(cart);
        Assertions.assertEquals(RestrictionStatus.MET, status);
    }

    @Test
    void testRestrictionBreached() {
        CategoryRestrictionRule rule = new CategoryRestrictionRule("paracetamol", 5);
        Cart cart = new Cart();
        CartItem item = new CartItem(1, "paracetamol", 10);
        cart.addItem(item);
        RestrictionStatus status =  rule.check(cart);
        Assertions.assertEquals(RestrictionStatus.BREACHED, status);
    }

    @Test
    void testRestriction2() {
        CategoryRestrictionRule rule = new CategoryRestrictionRule("paracetamol", 5);
        Cart cart = new Cart();
        CartItem item1 = new CartItem(1, "paracetamol", 3);
        CartItem item2 = new CartItem(2, "paracetamol", 3);
        cart.addItem(item1);
        cart.addItem(item2);
        RestrictionStatus status =  rule.check(cart);
        Assertions.assertEquals(RestrictionStatus.BREACHED, status);
    }
}