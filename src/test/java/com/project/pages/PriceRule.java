package com.project.pages;

import java.util.Map;

public final class PriceRule extends BasePage {
    public enum OfferType { NONE, BOGOF, THREE_FOR_TWO }

    public static final class Offer {
        private final OfferType type;
        public Offer(OfferType type) { this.type = type; }
        public OfferType getType() { return type; }

        public static final Offer NONE = new Offer(OfferType.NONE);
        public static final Offer BOGOF = new Offer(OfferType.BOGOF);
        public static final Offer THREE_FOR_TWO = new Offer(OfferType.THREE_FOR_TWO);
    }

    private final int unitPricePence;
    private final Offer offer;

    public PriceRule(int unitPricePence, Offer offer) {
        this.unitPricePence = unitPricePence;
        this.offer = offer;
    }

    public int getUnitPricePence() { return unitPricePence; }
    public Offer getOffer() { return offer; }

    public static Map<String, PriceRule> defaultCatalog() {
        return Map.of(
                "APPLE",  new PriceRule(35, Offer.NONE),
                "BANANA", new PriceRule(20, Offer.NONE),
                "MELON",  new PriceRule(50, Offer.BOGOF),
                "LIME",   new PriceRule(15, Offer.THREE_FOR_TWO)
        );
    }
}
