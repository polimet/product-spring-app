package pages;

import com.microsoft.playwright.Page;

public class DashboardPage {

    private final Page page;

    public DashboardPage(Page page) {
        this.page = page;
    }

    public boolean isLoaded() {
        page.waitForURL("**/dashboard");
        return page.url().contains("/dashboard")
                && page.locator("text=Welcome").isVisible();
    }
}
