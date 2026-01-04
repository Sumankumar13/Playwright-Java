package NavigateTest;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import com.microsoft.playwright.options.SelectOption;

public class NavigateTest {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();

        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );

        Page page = browser.newPage();
        page.navigate("https://rahulshettyacademy.com/AutomationPractice/");

        System.out.println("Website opened successfully!");

        //to click on the check box and also verify
        page.locator("//input[@value='radio2']").click();
        assertThat(page.locator("//input[@value='radio2']")).isChecked();


        //TO fill suggestion class example
        Locator autocomplete  = page.locator("//input[@id='autocomplete']");
        if(autocomplete.isEditable()) {
        autocomplete.fill("India");
        System.out.println("Autocomplete filled successfully!");
        } else {
            System.out.println("Autocomplete not editable");
        }
        

        ///Selecting from dropdown
      Locator dropdown = page.locator("#dropdown-class-example");

        if (dropdown.isVisible()) {
        page.selectOption(
        "#dropdown-class-example",
        new SelectOption().setIndex(2));
        System.out.println("Dropdown option selected successfully!");
        } else {
            System.out.println("Dropdown not visible");
        }


        page.locator("//label[normalize-space()='Option2']").click();


        Locator priceCells = page.locator("//tbody//tr/td[last()]");

        for (int i = 0; i < priceCells.count(); i++) {

        String priceText = priceCells.nth(i).innerText().trim();

        int price = Integer.parseInt(priceText);
        if (price == 0) {
        System.out.println("Price is 0. Stopping execution.");
        break; //  STOP here
    }

    System.out.println("Price: " + price);
}

















        //page.locator("#email1").fill("admin@email.com");
        //page.getByPlaceholder("Enter Email").fill("admin@email.com");


        //page.locator("#password1").fill("admin@123");
       //// page.locator("button[type='submit']").click();
        //page.waitForTimeout(3000);
 




        page.waitForTimeout(3000);
        page.close();
        

}}