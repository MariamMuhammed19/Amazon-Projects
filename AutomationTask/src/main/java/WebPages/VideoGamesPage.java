package WebPages;

import Driver.DriverClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class VideoGamesPage extends DriverClass {

     By freeShippingFilter = By.xpath("//*[@id=\"s-refinements\"]/div[2]/ul/li/span/a/div[1]/label/i");
     By newStateFilter = By.xpath("//*[@id=\"p_n_condition-type/28071525031\"]/span/a/div/label/i");
     By sortList = By.id("a-autoid-0-announce");
     By sortHighToLowBtn = By.linkText("Price: High to Low");
     By menuProducts = By.xpath("//div[@data-component-type='s-search-result']");
     By itemsPrice = By.className("a-price-whole");
     By addToCartBtn = By.id("add-to-cart-button");
     By warrantyPanel = By.id("attach-warranty-pane");
     By dismissBtn = By.xpath("//*[@id=\"attachSiNoCoverage\"]/span/input");
     By cartConfirmation = By.id("add-to-cart-confirmation-image");
     By navigateToNextPage = By.linkText("Next");
     By productsNames = By.cssSelector("h2");
    public VideoGamesPage(WebDriver driver) {
        super(driver);
    }

    public void filterItems() {
        wait.until(ExpectedConditions.elementToBeClickable(freeShippingFilter)).click();
        wait.until(ExpectedConditions.elementToBeClickable(newStateFilter)).click();
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(menuProducts));
    }

    public void sortItemsHighToLow() {
        driver.findElement(sortList).click();
        driver.findElement(sortHighToLowBtn).click();
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(menuProducts));
    }

    public List<String> addItemsToCart(int maxPrice) throws InterruptedException {

        List<String> addedProducts = new ArrayList<>();

        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(menuProducts));
        List<WebElement> products = driver.findElements(menuProducts);

        for (int i = 0; i < products.size(); i++) {

            products = driver.findElements(menuProducts);
            WebElement product = products.get(i);


            List<WebElement> priceElements = product.findElements(itemsPrice); // Get price
            if (priceElements.isEmpty()) continue;

            String priceText = priceElements.get(0).getText().replace(",", "");
            int price = Integer.parseInt(priceText);

            if (price < maxPrice) {

                String productTitle = product.findElement(productsNames).getText();
                product.findElement(itemsPrice).click();
                wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();   // Add to cart

                List<WebElement> warranty = driver.findElements(warrantyPanel);   // Dismiss warranty
                if (!warranty.isEmpty() && warranty.get(0).isDisplayed()) {
                    wait.until(ExpectedConditions.elementToBeClickable(dismissBtn)).click();
                }

                wait.until(ExpectedConditions.visibilityOfElementLocated(cartConfirmation));

                addedProducts.add(productTitle);

                driver.navigate().back();  // Navigate to products
                Thread.sleep(1000);
                driver.navigate().back();

                wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(menuProducts));
            }
        }
        if(addedProducts.isEmpty()){ //If no products found, go to next page.
            List<WebElement> nextButton = driver.findElements(navigateToNextPage);
            if (!nextButton.isEmpty()) {
                nextButton.get(0).click();
                wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(menuProducts));
                addItemsToCart(maxPrice);
            }
        }
        return addedProducts;
    }
}