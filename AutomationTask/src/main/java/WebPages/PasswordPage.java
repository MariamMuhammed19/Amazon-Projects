package WebPages;

import Driver.DriverClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class PasswordPage extends DriverClass {

     By passwordInput = By.xpath("//*[@id=\"ap_password\"]");
     By signInBtn = By.xpath("//*[@id=\"signInSubmit\"]");

    public PasswordPage(WebDriver driver){
       super(driver);
    }

    public void passwordLogin(String password){
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(password);
        wait.until(ExpectedConditions.elementToBeClickable(signInBtn)).click();
    }

}
