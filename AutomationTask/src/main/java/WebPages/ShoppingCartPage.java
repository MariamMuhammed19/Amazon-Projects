package WebPages;

import Driver.DriverClass;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.junit.Assert;
import java.util.Arrays;
import java.util.List;

public class ShoppingCartPage extends DriverClass {

     By cartBtn = By.id("nav-cart-count-container");
     By proceedPaymentBtn = By.name("proceedToRetailCheckout");
     By addressForm = By.id("main-continue-form");
     By countryDropdown = By.xpath("//*[@id=\"address-ui-widgets-countryCode-dropdown-nativeId\"]");
     By fullNameField = By.xpath("//*[@id=\"address-ui-widgets-enterAddressFullName\"]");
     By phoneNumberField = By.xpath("//*[@id=\"address-ui-widgets-enterAddressPhoneNumber\"]");
     By streetNameField= By.xpath("//*[@id=\"address-ui-widgets-enterAddressLine1\"]");
     By buildingNoField = By.xpath("//*[@id=\"address-ui-widgets-enter-building-name-or-number\"]");
     By areaField = By.xpath("//*[@id=\"address-ui-widgets-enterAddressCity\"]");
     By areaOptions = By.xpath("//*[@id=\"address-ui-widgets-enterAddressFormContainer\"]/div[1]/div/div[12]");
     By districtField = By.xpath("//*[@id=\"address-ui-widgets-enterAddressDistrictOrCounty\"]");
     By districtOptions = By.xpath("//*[@id=\"address-ui-widgets-enterAddressFormContainer\"]/div[1]/div/div[14]");
     By changeAddress = By.partialLinkText("Change");
     By addAddress = By.partialLinkText("new delivery address");
     By changeNewAddress = By.id("checkout-primary-continue-button-id-announce");
     By itemsInCart = By.className("a-truncate-cut");

    public ShoppingCartPage(WebDriver driver){
        super(driver);
    }

    // Navigate to cart
    public void goToShoppingCart() {

        WebElement cart = wait.until(ExpectedConditions.presenceOfElementLocated(cartBtn));

        // Scroll properly to center of screen
        scrollToCenter(cart);

        wait.until(ExpectedConditions.visibilityOf(cart));
        wait.until(ExpectedConditions.elementToBeClickable(cart));

        try {
            cart.click();
        } catch (ElementClickInterceptedException e) {
            clickToCenter(cart);
        }
    }

    // Proceed to checkout
    public void proceedToPay() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedPaymentBtn)).click();

        if (!driver.findElements(changeAddress).isEmpty()) {        //Click on change if exists
            wait.until(ExpectedConditions.elementToBeClickable(changeAddress)).click();
            wait.until(ExpectedConditions.elementToBeClickable(addAddress)).click();
        }
        else{
            wait.until(ExpectedConditions.elementToBeClickable(addAddress)).click(); // If change doesn't exist click add new address
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(addressForm));
    }

    public void addAddressInformation(String countryValue, String fullName, String phoneNumber,
                                      String streetName, String buildingNo, String area, String district) throws InterruptedException {

        WebElement countryElement = wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown));
        Select menuOfCountries = new Select(countryElement);
        menuOfCountries.selectByValue(countryValue);

        driver.findElement(fullNameField).sendKeys(fullName);
        driver.findElement(phoneNumberField).sendKeys(phoneNumber);
        driver.findElement(streetNameField).sendKeys(streetName);
        driver.findElement(buildingNoField).sendKeys(buildingNo);

        //select area
        WebElement areaInput = wait.until(ExpectedConditions.visibilityOfElementLocated(areaField));
        areaInput.sendKeys(area);

        wait.until(ExpectedConditions.visibilityOfElementLocated(areaOptions));
        areaInput.sendKeys(Keys.ARROW_DOWN);
        Thread.sleep(2000);
        areaInput.sendKeys(Keys.ENTER);

        //select district
        WebElement districtInput = wait.until(ExpectedConditions.visibilityOfElementLocated(districtField));

        Thread.sleep(2000);
        districtInput.sendKeys(district);
        wait.until(ExpectedConditions.visibilityOfElementLocated(districtOptions));

        districtInput.sendKeys(Keys.ARROW_DOWN);
        Thread.sleep(2000);
        districtInput.sendKeys(Keys.ENTER);

        WebElement addBtn = driver.findElement(changeNewAddress);
        scrollView(addBtn);
        clickInScrollView(addBtn);
    }
    public void ensureItemsAdded(List<String> expectedProducts) {   //Assert that the added products exist in the cart page
        List<WebElement> itemsAdded = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(itemsInCart));

        for (String expected : expectedProducts) {
            boolean found = false;
            List<String> expectedWords = Arrays.asList(expected.toLowerCase().split("\\s+"));

            for (WebElement addedItem : itemsAdded) {
                String cartText = addedItem.getText().toLowerCase();

                long matchCount = expectedWords.stream().filter(cartText::contains).count();
                if (matchCount >= Math.max(1, expectedWords.size() / 2)) { // match at least half the words
                    found = true;
                    break;
                }
            }
            Assert.assertTrue("Expected product not found in cart: " + expected, found);
        }
    }
}