package test;

import net.datafaker.Faker;
import org.example.CheckOutPage;
import org.example.HomePage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import java.time.Duration;
import driver.DriverManager;


public class HomeTest {

    private HomePage homePage;
    private CheckOutPage checkOutPage;


    @BeforeClass
    public void setUp(){
        // Ir a la HOME, no al checkout
        DriverManager.getDriver().get("https://logofree.esy.es/");
        homePage = new HomePage();
    }

    @Test
    public void testGoToCheckOut(){

        //Libreria de Datos Random
        Faker faker = new Faker();
        String nombre = faker.name().name();
        String apellido = faker.name().lastName();
        String country = faker.country().name();
        //Libreria de Datos Random

        homePage.addProductToCart();          // añade (y confirma “added”)
        checkOutPage = homePage.goToCart();   // clic en “View cart”
        checkOutPage.proceedTocheckout();     // clic en “Proceed to checkout”

        // Completar datos
        checkOutPage.enterFirstName(nombre);
        checkOutPage.enterLastName(apellido);
        checkOutPage.selectCountry(country);
    }

        /*
       driver.get("https://logofree.esy.es/");

       //Hacemos  click en Add to cart del primer producto
       driver.findElement(By.xpath("(//a[@class=\"button product_type_simple add_to_cart_button ajax_add_to_cart\"])[1]")).click();

       //Espera implicita
       //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

       //Espera Explicita
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       WebElement btnViewCart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@title='View cart']")));
       btnViewCart.click();

       //Hacemos Click en el boton Proceed to chechkout
       driver.findElement(By.xpath("//a[@class=\"checkout-button button alt wc-forward\"]")).click();

       //Completanos el First Name
       driver.findElement(By.xpath("//input[@name=\"billing_first_name\"]")).sendKeys("Mayre");

       //Completamos en Last Name
       driver.findElement(By.xpath("//input[@name=\"billing_last_name\"]")).sendKeys("Romero");

       //Seleccionamos a un pais del dropdown de country
       WebElement dropdownCountry = driver.findElement(By.id("billing_country"));
       Select selectCountry = new Select(dropdownCountry);
       selectCountry.selectByVisibleText("Argentina");


       //Seleccionamos el estado
       WebElement dropdownStateCountry = driver.findElement(By.id("billing_state"));
       Select selectState = new Select(dropdownStateCountry);
       selectState.selectByVisibleText("Entre Ríos");

       //Completamos el campo Phone
       driver.findElement(By.id("billing_phone")).sendKeys("1234567890000");

       //Completamos el campo de correo
       driver.findElement(By.id("billing_email")).sendKeys("correoUno@gmail.com");



       //Pausa de 20 segundos para ver los resultados
       try{
           Thread.sleep(20000);
       }catch(InterruptedException e){
           e.printStackTrace();
       }*/


    @AfterClass
    public void tearDown(){
        DriverManager.quitDriver();
    }

}

