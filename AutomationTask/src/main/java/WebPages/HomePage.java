package WebPages;

import Driver.DriverClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class HomePage extends DriverClass {

     By navigationBtn = By.id("nav-link-accountList");

    public HomePage(WebDriver driver){
        super(driver);
    }

    public void clickOnNavigate(){
        wait.until(ExpectedConditions.elementToBeClickable(navigationBtn)).click();
    }
}
