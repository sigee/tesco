package hu.sigee.restriction.rule;

import hu.sigee.cart.Cart;
import hu.sigee.cart.CartItem;
import hu.sigee.restriction.RestrictionStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class NewRestrictionRuleTest {

    @Test
    void testNewRestrictionRuleHappyPath1() {
        NewRestrictionRule rule = new NewRestrictionRule(RestrictionScope.ITEM, 5);
        Cart cart = new Cart();
        CartItem item = new CartItem(1, "category", 1);
        cart.addItem(item);
        RestrictionStatus status =  rule.check(cart);
        Assertions.assertEquals(RestrictionStatus.MET, status);
    }

    @Test
    void testNewRestrictionRuleHappyPath2() {
        NewRestrictionRule rule = new NewRestrictionRule(RestrictionScope.CART, 5, "paracetamol");
        Cart cart = new Cart();
        CartItem item = new CartItem(1, "paracetamol", 1);
        cart.addItem(item);
        RestrictionStatus status =  rule.check(cart);
        Assertions.assertEquals(RestrictionStatus.MET, status);
    }

    @Test
    void testNewRestrictionRuleBreached1() {
        NewRestrictionRule rule = new NewRestrictionRule(RestrictionScope.ITEM, 5);
        Cart cart = new Cart();
        CartItem item = new CartItem(1, "category", 6);
        cart.addItem(item);
        RestrictionStatus status =  rule.check(cart);
        Assertions.assertEquals(RestrictionStatus.BREACHED, status);
    }

    @Test
    void testNewRestrictionRuleBreached2() {
        NewRestrictionRule rule = new NewRestrictionRule(RestrictionScope.CART, 5, "paracetamol");
        Cart cart = new Cart();
        CartItem item = new CartItem(1, "paracetamol", 10);
        cart.addItem(item);
        RestrictionStatus status =  rule.check(cart);
        Assertions.assertEquals(RestrictionStatus.BREACHED, status);
    }

    @Test
    void testNewRestrictionRuleBreached3() {
        NewRestrictionRule rule = new NewRestrictionRule(RestrictionScope.CART, 5, "paracetamol");
        Cart cart = new Cart();
        CartItem item1 = new CartItem(1, "paracetamol", 3);
        CartItem item2 = new CartItem(2, "paracetamol", 3);
        cart.addItem(item1);
        cart.addItem(item2);
        RestrictionStatus status =  rule.check(cart);
        Assertions.assertEquals(RestrictionStatus.BREACHED, status);
    }

    @Test
    void testNewRestrictionRuleHappyPath3() {
        NewRestrictionRule rule = new NewRestrictionRule(RestrictionScope.CART, 5, "paracetamol");
        Cart cart = new Cart();
        CartItem item1 = new CartItem(1, "chocolate", 3);
        CartItem item2 = new CartItem(2, "paracetamol", 3);
        cart.addItem(item1);
        cart.addItem(item2);
        RestrictionStatus status =  rule.check(cart);
        Assertions.assertEquals(RestrictionStatus.MET, status);
    }

    @Test
    void testNewRestrictionRuleHappyPath4() {
        NewRestrictionRule rule = new NewRestrictionRule(RestrictionScope.ITEM, 5);
        Cart cart = new Cart();
        CartItem item1 = new CartItem(1, "category", 4);
        CartItem item2 = new CartItem(2, "category", 2);
        cart.addItem(item1);
        cart.addItem(item2);
        RestrictionStatus status =  rule.check(cart);
        Assertions.assertEquals(RestrictionStatus.MET, status);
    }

    @Test
    void testNewRestrictionRuleBreached4() {
        NewRestrictionRule rule = new NewRestrictionRule(RestrictionScope.CART, 5);
        Cart cart = new Cart();
        CartItem item1 = new CartItem(1, "chocolate", 3);
        CartItem item2 = new CartItem(2, "paracetamol", 3);
        cart.addItem(item1);
        cart.addItem(item2);
        RestrictionStatus status =  rule.check(cart);
        Assertions.assertEquals(RestrictionStatus.BREACHED, status);
    }

    @Test
    void testNewRestrictionRuleHappyPath5() {
        NewRestrictionRule rule = new NewRestrictionRule(RestrictionScope.ITEM, 3, "paracetamol");
        Cart cart = new Cart();
        CartItem item1 = new CartItem(1, "chocolate", 4);
        CartItem item2 = new CartItem(2, "paracetamol", 2);
        cart.addItem(item1);
        cart.addItem(item2);
        RestrictionStatus status =  rule.check(cart);
        Assertions.assertEquals(RestrictionStatus.MET, status);
    }

    @Test
    void testNewRestrictionRuleHappyPath6() {
        NewRestrictionRule rule = new NewRestrictionRule(RestrictionScope.ITEM, 3, "paracetamol");
        Cart cart = new Cart();
        CartItem item1 = new CartItem(1, "chocolate", 2);
        CartItem item2 = new CartItem(2, "paracetamol", 4);
        cart.addItem(item1);
        cart.addItem(item2);
        RestrictionStatus status =  rule.check(cart);
        Assertions.assertEquals(RestrictionStatus.BREACHED, status);
    }
}
