package hu.sigee.restriction;

import hu.sigee.cart.Cart;
import hu.sigee.restriction.rule.RestrictionRule;

import java.util.List;

public class RestrictionEngine {
    private List<RestrictionRule> rules;

    public RestrictionEngine(List<RestrictionRule> rules) {
        this.rules = rules;
    }

    public RestrictionStatus check(Cart cart) {
        for (RestrictionRule rule: rules) {
            if (rule.check(cart) == RestrictionStatus.BREACHED) {
                return RestrictionStatus.BREACHED;
            }
        }
        return RestrictionStatus.MET;
    }
}
