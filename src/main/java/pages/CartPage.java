package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class CartPage {

    WebDriver driver;

    By cartCount = By.id("nav-cart-count");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    
    	public int getCartCount() {
    	    String count = driver.findElement(cartCount).getText();
    	    return Integer.parseInt(count);
    	}
}