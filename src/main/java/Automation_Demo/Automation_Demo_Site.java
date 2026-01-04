package Automation_Demo;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Automation_Demo_Site {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions(). setHeadless(false));
        Page page = browser.newPage();
        page.navigate("https://demo.automationtesting.in/Index.html");

        //fill email id
        page.locator("//input[@id='email']").fill("sudvbu@gmail.com");
        //click on next
        page.locator("//img[@id='enterimg']").click();
        //fill name box
        Locator inputName = page.locator("input[placeholder='First Name']");
        if(inputName.isEditable()){
            inputName.fill("Suman");
        }else{
            System.out.println("not editable");
        }

        //fill last name
        Locator lastName = page.locator("//input[@placeholder='Last Name']");
        if(lastName.isEditable() && lastName.isVisible()){
            lastName.fill("kumar");
        }else{
            System.out.println("sorry not editable");
        }

        //Filling Addresses
        Locator address = page.locator("textarea[ng-model='Adress']");
        address.fill("Kaurihar bhagwanpur raxaul \n Bihar, India");

        //fill email
        Locator email = page.locator("//input[@type='email']");
        email.fill("sumcundcdb@gmail.com");

        //fill phone number 
        Locator phoneNumber = page.locator("//input[@type='tel']");
        phoneNumber.fill("+91 989657888");


        //click on checkbox
        Locator checkbox = page.locator("//input[@value='Male']");
        if(!checkbox.isChecked()){
            checkbox.check();
        }else{
            System.out.println("checkbox already checked");
        }

        Locator skilldrp = page.locator("//input[@id='checkbox1']");
        if(!skilldrp.isChecked()){
            skilldrp.check();
        }else{
            System.out.println("skilldrp already checked");
        }


        //select language
        Locator language = page.locator("//div[@id='msdd']");
        language.click();
        Locator languageOption = page.locator("//ul[contains(@class,'ui-autocomplete')]//a[normalize-space()='English']");
        languageOption.click();
        page.locator("body").click();

        //select skills from dropdown
        Locator skills = page.locator("//select[@id='Skills']");
        skills.selectOption("Java");

        //select country
        Locator country = page.locator("//span[@role='combobox']");
        country.click();
        Locator countryOption = page.locator("//input[@role='textbox']");
        countryOption.fill("India");
        countryOption.click();
        page.keyboard().press("Enter");


         //select year, month , date of birth
        Locator year = page.locator("//select[@id='yearbox']");
        year.click();
        year.selectOption("1995");

        Locator month = page.locator("//select[@placeholder='Month']");
        month.click();
        month.selectOption("February");

        Locator date = page.locator("//select[@id='daybox']");
        date.click();
        date.selectOption("15");
        page.locator("body").click();

        //fill password
        Locator password = page.locator("//input[@id='firstpassword']");
        password.fill("Suman@1234");
        //fill confirm password
        Locator confirmPassword = page.locator("//input[@id='secondpassword']");
        confirmPassword.fill("Suman@1234");

        
        Locator submit = page.locator("//button[@id='submitbtn']");
        submit.click();


        page.waitForTimeout(7000); 
        page.close();
        browser.close();
        playwright.close();
    }

    
}
