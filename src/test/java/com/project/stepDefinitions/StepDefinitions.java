package com.project.stepDefinitions;



import com.project.pages.Checkout;
import com.project.pages.PriceRule;
import io.cucumber.java.en.*;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.ArrayList;
import java.util.List;

public class StepDefinitions {
    private Checkout checkout;
    private List<String> basket;
    private Integer totalPence;

    @Given("I have a shopping basket")
    public void haveBasket() {
        checkout = new Checkout(PriceRule.defaultCatalog());
        basket = new ArrayList<>();
        totalPence = null;
    }

    // Single annotation is enough; Cucumber matches by text, not Given/When
    @When("I add {string} to the basket")
    public void addOne(String item) {
        basket.add(item);
    }

    @When("I add {int} {string} to the basket")
    public void addMany(int count, String item) {
        for (int i = 0; i < count; i++) basket.add(item);
    }

    @When("I check the total cost")
    public void checkTotal() {
        totalPence = checkout.totalPence(basket);
    }

    @Then("the total cost should be {int}p")
    public void assertTotal(int expected) {
        assertThat(totalPence).isEqualTo(expected);
    }
}
