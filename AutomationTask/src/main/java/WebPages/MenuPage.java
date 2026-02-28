package WebPages;

import Driver.DriverClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MenuPage extends DriverClass {

     By allMenuBar = By.xpath("//*[@id=\"nav-hamburger-menu\"]");
     By selectAll = By.xpath("//*[@id=\"hmenu-content\"]/div[1]/section[3]/ul/li[5]/a[1]");
     By allVideoGamesList = By.xpath("//*[@id=\"hmenu-content\"]/div[1]/section[3]/ul/ul/li[10]/a");
     By allvideoGamesBtn = By.xpath("//a[text()='All Video Games']");

    public MenuPage(WebDriver driver){
      super(driver);
    }

    public void openVideoGamesPage(){
        wait.until(ExpectedConditions.elementToBeClickable(allMenuBar)).click();
        wait.until(ExpectedConditions.elementToBeClickable(selectAll)).click();
        wait.until(ExpectedConditions.elementToBeClickable(allVideoGamesList)).click();
    }

    public void selectAllVideoGames(){
        WebElement allGamesElement= wait.until(ExpectedConditions.visibilityOfElementLocated(allvideoGamesBtn));
        scrollView(allGamesElement);
        clickInScrollView(allGamesElement);
    }

}
