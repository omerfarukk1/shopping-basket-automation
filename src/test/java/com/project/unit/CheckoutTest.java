package com.project.unit;

import com.project.pages.Checkout;
import com.project.pages.PriceRule;
import org.junit.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class CheckoutTest {

    private final Map<String, PriceRule> catalog = PriceRule.defaultCatalog();
    private final Checkout checkout = new Checkout(catalog);

    @Test
    public void emptyBasketShouldBeZero() {
        int total = checkout.totalPence(List.of());
        assertThat(total).isEqualTo(0);
    }

    @Test
    public void singleItemsNoOffers() {
        int total = checkout.totalPence(List.of("Apple", "Banana"));
        assertThat(total).isEqualTo(35 + 20);
    }

    @Test
    public void melonBogofOffer() {
        assertThat(checkout.totalPence(List.of("Melon"))).isEqualTo(50);
        assertThat(checkout.totalPence(List.of("Melon","Melon"))).isEqualTo(50);
        assertThat(checkout.totalPence(List.of("Melon","Melon","Melon"))).isEqualTo(100);
        assertThat(checkout.totalPence(List.of("Melon","Melon","Melon","Melon"))).isEqualTo(100);
    }

    @Test
    public void limeThreeForTwoOffer() {
        assertThat(checkout.totalPence(List.of("Lime"))).isEqualTo(15);
        assertThat(checkout.totalPence(List.of("Lime","Lime"))).isEqualTo(30);
        assertThat(checkout.totalPence(List.of("Lime","Lime","Lime"))).isEqualTo(30);
        assertThat(checkout.totalPence(List.of("Lime","Lime","Lime","Lime"))).isEqualTo(45);
        assertThat(checkout.totalPence(List.of("Lime","Lime","Lime","Lime","Lime"))).isEqualTo(60);
        assertThat(checkout.totalPence(List.of("Lime","Lime","Lime","Lime","Lime","Lime"))).isEqualTo(60);
    }

    @Test
    public void mixedBasketAllRules() {
        // 2 apples (70) + 1 banana (20) + 3 melons (BOGOF -> 100) + 4 limes (3-for-2 -> 45) = 235
        int total = checkout.totalPence(List.of("Apple", "Apple", "Banana",
                "Melon", "Melon", "Melon",
                "Lime", "Lime", "Lime", "Lime"));
        assertThat(total).isEqualTo(235);
    }

    @Test
    public void itemNamesAreTrimmedAndCaseInsensitive() {
        int total = checkout.totalPence(List.of(" apple ", "BANANA", "  lime  "));
        assertThat(total).isEqualTo(35 + 20 + 15);
    }

    @Test(expected = IllegalArgumentException.class)
    public void unknownItemThrows() {
        checkout.totalPence(List.of("Kiwi"));
    }
}
