package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class exercise {
    public static void main(String[] args) {


        ChromeOptions option = new ChromeOptions();
        option.addArguments("--incognito");
        WebDriver driver = new ChromeDriver(option);
        driver.manage().window().maximize();
        driver.get("https://www.automationexercise.com/");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.findElement(By.linkText("Signup / Login")).click();
        driver.findElement(By.name("name")).sendKeys("Duaa Saleh");
        driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("duaa4@test.com");
        driver.findElement(By.cssSelector("button[data-qa=\"signup-button\"]")).click();

        driver.findElement(By.id("id_gender2")).click();
        driver.findElement(By.id("password")).sendKeys("123456789");
        driver.findElement(By.id("days")).sendKeys("3");
        driver.findElement(By.id("months")).sendKeys("May");
        driver.findElement(By.id("years")).sendKeys("2000");
        driver.findElement(By.id("newsletter")).click();
        driver.findElement(By.id("optin")).click();

        driver.findElement(By.id("first_name")).sendKeys("Duaa");
        driver.findElement(By.id("last_name")).sendKeys("Saleh");
        driver.findElement(By.id("address1")).sendKeys("DRS, Cairo");
        driver.findElement(By.id("state")).sendKeys("Cairo");
        driver.findElement(By.id("city")).sendKeys("New Cairo");
        driver.findElement(By.id("zipcode")).sendKeys("12345");
        driver.findElement(By.id("mobile_number")).sendKeys("01234567899");
        driver.findElement(By.xpath("//button[@data-qa='create-account']")).click();

        driver.findElement(By.xpath("//a[@data-qa='continue-button']")).click();

        driver.navigate().to("https://www.automationexercise.com/products");
        driver.findElement(By.id("search_product")).sendKeys("blue");
        driver.findElement(By.id("submit_search")).click();

        driver.findElement(By.xpath("(//div[@class='productinfo text-center'])[3]/p"));
        String productName = driver.findElement(By.xpath("(//div[@class='productinfo text-center'])[3]/p")).getText();
        String productPrice = driver.findElement(By.xpath("(//div[@class='productinfo text-center'])[3]/h2")).getText();

        System.out.println("Name: " + productName);
        System.out.println("Price: " + productPrice);

        driver.findElement(By.xpath("(//div[@class='productinfo text-center'])[3]//a[contains(text(),'Add to cart')]")).click();
        driver.findElement(By.linkText("View Cart")).click();

        String color = driver.findElement(By.xpath("//a[text()='Proceed To Checkout']")).getCssValue("color");
        System.out.println("Checkout button color: " + color);
        driver.findElement(By.xpath("//a[text()='Proceed To Checkout']")).click();

        driver.findElement(By.linkText("Place Order")).click();

        System.out.println("Order placed successfully!");

        driver.quit();


    }
}