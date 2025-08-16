package com.blankfactor.steps;

import com.blankfactor.core.BaseTest;
import com.blankfactor.pages.HomePage;
import com.blankfactor.pages.RetirementWealthPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class Steps {
    private WebDriver driver;
    private HomePage home;
    private RetirementWealthPage retirement;

    @Before
    public void setUp() {
        BaseTest.start();
        driver = BaseTest.driver();
        home = new HomePage(driver);
        retirement = new RetirementWealthPage(driver);
    }

    @After
    public void tearDown() {
        BaseTest.stop();
    }

    @Given("I open the Blankfactor home page")
    public void i_open_the_home_page() {
        home.open();
    }

    @And("I accept the cookie policy if present")
    public void i_accept_cookie_policy_if_present() {
        home.acceptCookiesIfPresent();
    }

    @When("I open the {string} menu and go to {string}")
    public void i_open_menu_and_go_to(String menu, String subitem) {
        home.openIndustriesRetirementAndWealth();
    }

    @When("I scroll to the Powering innovation in retirement services section")
    public void i_scroll_to_section() {
    	retirement.i_scroll_to_pi_section(driver);
    }

    @When("I capture the text from the 3rd tile in that section")
    public void i_capture_text_from_third_tile() {
    	retirement.hover_3rd_tile_sesion();
        String text = retirement.captureThirdTileText();
        Assert.assertTrue(text != null && !text.isEmpty(), "Third tile text should not be empty");
    }

    @When("I scroll to the bottom and click {string}")
    public void i_click_lets_get_started(String buttonText) {
        retirement.clickLetsGetStartedAtBottom();
    }

    @Then("the page URL should contain {string} or {string}")
    public void the_page_url_should_contain_or(String a, String b) {
        String url = driver.getCurrentUrl().toLowerCase();
        Assert.assertTrue(url.contains(a) || url.contains(b),
                "Expected URL to contain '" + a + "' or '" + b + "' but was: " + url);
    }

    @And("the page title should not be empty")
    public void the_page_title_should_not_be_empty() {
        Assert.assertFalse(driver.getTitle().trim().isEmpty(), "Title should not be empty");
    }

    @And("I print the page title")
    public void i_print_the_page_title() {
        System.out.println("Page title: " + driver.getTitle());
    }
}
