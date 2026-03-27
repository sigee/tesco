package hu.sigee.restriction;

import hu.sigee.cart.Cart;
import hu.sigee.cart.CartItem;
import hu.sigee.restriction.rule.CategoryRestrictionRule;
import hu.sigee.restriction.rule.QuantityRestrictionRule;
import hu.sigee.restriction.rule.RestrictionRule;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class RestrictionEngineTest {

    @Test
    void checkHappyPath() {
        RestrictionRule rule1 = new QuantityRestrictionRule(10);
        RestrictionRule rule2 = new CategoryRestrictionRule("paracetamol", 5);
        RestrictionEngine engine = new RestrictionEngine(List.of(rule1, rule2));
        Cart cart = new Cart();
        CartItem item1 = new CartItem(1, "paracetamol", 1);
        CartItem item2 = new CartItem(2, "analgesic", 3);
        cart.addItem(item1);
        cart.addItem(item2);

        RestrictionStatus status = engine.check(cart);

        Assertions.assertEquals(RestrictionStatus.MET, status);
    }

    @Test
    void checkBreached() {
        RestrictionRule rule1 = new QuantityRestrictionRule(10);
        RestrictionRule rule2 = new CategoryRestrictionRule("paracetamol", 5);
        RestrictionEngine engine = new RestrictionEngine(List.of(rule1, rule2));
        Cart cart = new Cart();
        CartItem item1 = new CartItem(1, "paracetamol", 11);
        CartItem item2 = new CartItem(2, "analgesic", 3);
        cart.addItem(item1);
        cart.addItem(item2);

        RestrictionStatus status = engine.check(cart);

        Assertions.assertEquals(RestrictionStatus.BREACHED, status);
    }

    @Test
    void checkBreached2() {
        RestrictionRule rule1 = new QuantityRestrictionRule(10);
        RestrictionRule rule2 = new CategoryRestrictionRule("paracetamol", 5);
        RestrictionEngine engine = new RestrictionEngine(List.of(rule1, rule2));
        Cart cart = new Cart();
        CartItem item1 = new CartItem(1, "paracetamol", 3);
        CartItem item2 = new CartItem(2, "paracetamol", 3);
        CartItem item3 = new CartItem(3, "analgesic", 3);
        cart.addItem(item1);
        cart.addItem(item2);
        cart.addItem(item3);

        RestrictionStatus status = engine.check(cart);

        Assertions.assertEquals(RestrictionStatus.BREACHED, status);
    }

}
