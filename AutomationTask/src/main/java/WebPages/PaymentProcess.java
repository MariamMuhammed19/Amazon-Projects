package WebPages;

import Driver.DriverClass;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class PaymentProcess extends DriverClass {

     By paymentByCod = By.cssSelector("input[type='radio'][name='ppw-instrumentRowSelection'][value*='paymentMethod=COD']");
     By paymentByValu = By.cssSelector("input[type='radio'][name='ppw-instrumentRowSelection'][value*='paymentMethod=Loan']");
     By discountField = By.cssSelector("div.a-column.a-span4.a-text-right.a-span-last");
     By subtotalPrice = By.xpath(
            "//ul[@id='subtotals-marketplace-table']//li" +
                    "[.//span[contains(@class,'break-word') and (contains(text(),'Items:') or contains(text(),'Shipping & handling:'))]]" +
                    "//div[contains(@class,'order-summary-line-definition')]//span[contains(@class,'aok-nowrap')]"
    );
     By totalAmountOfItems = By.xpath(
            "(//ul[@id='subtotals-marketplace-table']//div[contains(@class,'order-summary-line-definition')])[last()]"
    );

    public PaymentProcess(WebDriver driver){
        super(driver);
    }


    public void choosePaymentOption() {
        try {
            WebElement codBtn = wait.until(ExpectedConditions.elementToBeClickable(paymentByCod));
            scrollView(codBtn);
            clickInScrollView(codBtn);
        } catch (TimeoutException e) {   //if the order cannot be paid by COD
            WebElement valuBtn = wait.until(ExpectedConditions.elementToBeClickable(paymentByValu));
            scrollView(valuBtn);
            clickInScrollView(valuBtn);
        }
    }
    public void checkTotalPrice(){

        List<WebElement> itemsPrices = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(subtotalPrice));

        double totalPrice = 0;
        for (int i = 0; i < itemsPrices.size(); i++) {
            String priceInString = itemsPrices.get(i).getText();
            String removeCurrency = priceInString.replaceAll("[^0-9.-]", "");
            double priceDouble = Double.parseDouble(removeCurrency);
            totalPrice+=priceDouble;

        }

        List<WebElement> discountElements = driver.findElements(discountField);

        if (!discountElements.isEmpty() && discountElements.get(0).isDisplayed()) {

            WebElement discount = discountElements.get(0);
            String discountText = discount.getText().replaceAll("[^0-9.-]", "");
            double discountValue = Double.parseDouble(discountText);

            totalPrice += discountValue;
        }

        WebElement totalAmount = wait.until(ExpectedConditions.visibilityOfElementLocated(totalAmountOfItems));
        String totalAmountString = totalAmount.getText().replaceAll("[^0-9.-]", "");
        double totalAmountDouble = Double.parseDouble(totalAmountString);

        Assert.assertEquals(totalPrice,totalAmountDouble,0.1);
    }
}