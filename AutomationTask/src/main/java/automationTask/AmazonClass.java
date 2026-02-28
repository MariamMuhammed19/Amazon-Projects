package automationTask;
import Driver.DriverClass;
import WebPages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class AmazonClass{

    public static void main(String [] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        DriverClass amazonClass = new DriverClass(driver);
        amazonClass.openWebsite();                           //Open Amazon Website

        HomePage homePage = new HomePage(driver);
        homePage.clickOnNavigate();

        EmailOrPhonePage emailOrPhone = new EmailOrPhonePage(driver);
        emailOrPhone.EmailOrPhoneLogin("1011436227");       //Enter Phone number then continue logging in

        PasswordPage password = new PasswordPage(driver);
        password.passwordLogin("Mariam_1234");//Enter password then login

        MenuPage menuPage = new MenuPage(driver);
        menuPage.openVideoGamesPage();
        menuPage.selectAllVideoGames();                    //Select All video games

        VideoGamesPage videoGamesPage = new VideoGamesPage(driver);   //Filter
        videoGamesPage.filterItems();
        videoGamesPage.sortItemsHighToLow();
        List<String> items = videoGamesPage.addItemsToCart(15000);

        ShoppingCartPage shoppingCartPage = new ShoppingCartPage(driver);
        shoppingCartPage.goToShoppingCart();
        shoppingCartPage.ensureItemsAdded(items);

        shoppingCartPage.proceedToPay();
        shoppingCartPage.addAddressInformation("EG","Mariam Mohamed Test","1011436227","Test Street"
        ,"2","15th of May City","15 May City");

        PaymentProcess paymentProcess = new PaymentProcess(driver);
        paymentProcess.choosePaymentOption();
        paymentProcess.checkTotalPrice();
    }
}
