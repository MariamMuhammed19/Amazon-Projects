package WebPages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import Driver.DriverClass;

public class EmailOrPhonePage extends DriverClass {

      By EmailOrPhoneLogin = By.xpath("//*[@id=\"ap_email_login\"]");
      By continueLogin = By.xpath("//*[@id=\"continue\"]/span/input");

     public EmailOrPhonePage(WebDriver driver){
          super(driver);
     }

     public void EmailOrPhoneLogin(String loginCred){
          wait.until(ExpectedConditions.visibilityOfElementLocated(EmailOrPhoneLogin)).sendKeys(loginCred);
          wait.until(ExpectedConditions.elementToBeClickable(continueLogin)).click();
     }
}
