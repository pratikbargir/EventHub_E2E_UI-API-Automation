package page_Actions;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.nio.file.Paths;

public class EventHub_pageActions {

    private final Page page;

    public EventHub_pageActions(Page page) {
        this.page = page;
    }
    public void hitTheUrl(String url) {
        page.navigate(url);
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/login_Page.png"))
                .setFullPage(true));
    }

    public void provideCredentials(String username, String password) {
        page.getByLabel("Email").fill(username);
        page.getByLabel("Password").fill(password);
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/credentials_filled.png"))
                .setFullPage(true));

    }

    public void clickOnSignInButton() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In")).click();
        page.waitForURL("https://eventhub.rahulshettyacademy.com/");
        if (page.url().equals("https://eventhub.rahulshettyacademy.com/")) {
            System.out.println("Login successful");
        } else {
            System.out.println("Login failed");
        }
        page.screenshot((new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/login_result.png"))
                .setFullPage(true)));
    }

    public void clickOnAdminTab() {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Admin")).click();
    }

    public void clickOnAddEventButton() {
        //page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Manage Events")).click();
        page.getByRole(
                AriaRole.NAVIGATION
        ).getByRole(
                AriaRole.LINK,
                new Locator.GetByRoleOptions().setName("Manage Events")
        ).click();
    }

    public void EventDetails(){

        page.getByLabel("Title").fill("QA Setup");
        page.getByPlaceholder("Describe the event…").fill("QA Setup meets to help associates to learn and grow in the QA field");
        page.getByLabel("Category").selectOption("Workshop");
        page.getByLabel("City").fill("Pune");
        page.getByLabel("Venue").fill("A1 Auditorium TCS Pune");
        page.getByLabel("Event Date & Time").fill("2027-01-01T10:00");
        page.getByLabel("Price ($)").fill("500");
        page.getByLabel("Total Seats").fill("1000");
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/event_details_filled.png"))
                .setFullPage(true));
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("+ Add Event")).click();
    }

    public void checkEventCreation() throws InterruptedException {

        page.getByRole(
                AriaRole.NAVIGATION
        ).getByRole(
                AriaRole.LINK,
                new Locator.GetByRoleOptions().setName("Events")
        ).click();
        Thread.sleep(10000);
        Locator carts = page.getByTestId("event-card");
        Locator AddedEvent = carts.filter(new Locator.FilterOptions().setHasText("QA Setup"));
        if (AddedEvent.isVisible()) {
            System.out.println("Event created successfully and is visible in the list of events.");
        } else {
            System.out.println("Event creation failed or the event is not visible in the list of events.");
        }
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/event_creation_result.png"))
                .setFullPage(true));
    }

}
