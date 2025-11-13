package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import driver.DriverManager;

public class HomePage {
    private WebDriver driver;

    //Localizadores a utilizar en el HomePage
    private By addToCarButton = By.xpath("(//a[contains(@class,'add_to_cart_button') and not(contains(@class,'added'))])[1]");
    private By viewCarButton = By.xpath("//a[@title='View cart']");

    //Constructor

    public HomePage(){

        this.driver = DriverManager.getDriver();
    }

    //Metodos
    public void addProductToCart(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(addToCarButton));
        driver.findElement(addToCarButton).click();
    }

    public CheckOutPage goToCart(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(viewCarButton));
        driver.findElement(viewCarButton).click();
        return new CheckOutPage();
    }

}
