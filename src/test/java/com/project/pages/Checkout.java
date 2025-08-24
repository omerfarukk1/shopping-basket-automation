package com.project.pages;

import java.util.*;

public class Checkout extends BasePage {
    private final Map<String, PriceRule> catalog;

    public Checkout(Map<String, PriceRule> catalog) {
        this.catalog = Objects.requireNonNull(catalog);
    }

    public int totalPence(List<String> items) {
        Objects.requireNonNull(items, "items");
        Map<String, Integer> counts = new HashMap<>();
        for (String raw : items) {
            String key = raw.trim().toUpperCase(Locale.ROOT);
            PriceRule rule = catalog.get(key);
            if (rule == null) throw new IllegalArgumentException("Unknown item: " + raw);
            counts.merge(key, 1, Integer::sum);
        }
        int total = 0;
        for (var e : counts.entrySet()) {
            PriceRule rule = catalog.get(e.getKey());
            total += lineTotal(rule, e.getValue());
        }
        return total;
    }

    private static int lineTotal(PriceRule rule, int qty) {
        int p = rule.getUnitPricePence();
        switch (rule.getOffer().getType()) {
            case NONE: return qty * p;
            case BOGOF: return ((qty + 1) / 2) * p;
            case THREE_FOR_TWO: return ((qty / 3) * 2 + (qty % 3)) * p;
            default: throw new IllegalStateException("Unexpected offer");
        }
    }
}
