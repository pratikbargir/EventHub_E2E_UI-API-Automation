package StepDef;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page_Actions.EventHub_pageActions;

public class EventHub_StepDef {
    private Playwright playwright;
    private Browser browser;
    private Page page;
    private EventHub_pageActions eventHub_pageActions;

    @Before
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
        eventHub_pageActions = new EventHub_pageActions(page);
    }

    @After
    public void tearDown() {
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
    @Given("I hit EventHub {string} endpoint")
    public void iHitEventHubEndpoint(String url) {
        eventHub_pageActions.hitTheUrl(url);
    }

    @When("I provide {string} and {string}")
    public void iProvideAnd(String Username, String Password) {
        eventHub_pageActions.provideCredentials(Username, Password);
    }

    @Then("I click on Sign In button")
    public void iClickOnSignInButton() {
        eventHub_pageActions.clickOnSignInButton();
    }

    @Then("I Click on Admin tab")
    public void iClickOnAdminTab() {
        eventHub_pageActions.clickOnAdminTab();
    }

    @Then("I Click on Add Event button")
    public void iClickOnAddEventButton() {
        eventHub_pageActions.clickOnAddEventButton();
    }

    @Then("I provide event details and click on Save button")
    public void iProvideEventDetailsAndClickOnSaveButton() {
        eventHub_pageActions.EventDetails();
    }

    @Then("I verify the event is added successfully")
    public void iVerifyTheEventIsAddedSuccessfully() throws InterruptedException {
        eventHub_pageActions.checkEventCreation();
    }

    @Then("I click on Events tab")
    public void iClickOnEventsTab() {
        eventHub_pageActions.clickOnEventsTab();
    }

    @And("I search for the event and click on Book button")
    public void iSearchForTheEventAndClickOnBookButton() throws InterruptedException {
        eventHub_pageActions.searchEventandBook();
    }

    @Then("I provide booking details and click on Book button")
    public void iProvideBookingDetailsAndClickOnBookButton() throws InterruptedException {
        eventHub_pageActions.provideBookingDetailsAndBook();
    }

    @Then("I verify the event is booked successfully")
    public void iVerifyTheEventIsBookedSuccessfully() throws InterruptedException {
        eventHub_pageActions.verifyBooking();
    }
}
