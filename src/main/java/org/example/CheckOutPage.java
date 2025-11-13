package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import driver.DriverManager;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckOutPage {
    private WebDriver driver;

    //Definir los localizadores que se encuentran en esta pagina

    private By firsNameField = By.xpath("//input[@name=\"billing_first_name\"]");
    private By lastNameField = By.xpath("//input[@name=\"billing_last_name\"]");
    private By countryDropdown = By.id("billing_country");
    private By proceedToCheckoutBtn = By.xpath("//a[@class='checkout-button button alt wc-forward']");
    //Constructor sin parametros
    public CheckOutPage(){
        this.driver = DriverManager.getDriver();
    }

    //Metodos
    public void enterFirstName(String firstName){
        driver.findElement(firsNameField).sendKeys(firstName);
    }
    public void enterLastName(String lastName){
        driver.findElement(lastNameField).sendKeys(lastName);
    }
    public void selectCountry(String  country){
        WebElement dropdownCountry = driver.findElement(countryDropdown);
        Select select = new Select(dropdownCountry);
        select.selectByVisibleText(country);
    }
    public void proceedTocheckout(){
        driver.findElement(proceedToCheckoutBtn).click();

    }




}
