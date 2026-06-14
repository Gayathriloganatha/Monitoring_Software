package Locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginlocators {

    WebDriver driver;

    public loginlocators(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[@id='customer_register_link']")
    public WebElement signIn;

    @FindBy(xpath = "//input[@name='customer[first_name]']")
    public WebElement firstName;

    @FindBy(xpath = "//input[@name='customer[last_name]']")
    public WebElement lastName;

    @FindBy(xpath = "//input[@name='customer[email]']")
    public WebElement emailAddress;

    @FindBy(xpath = "//input[@name='customer[password]']")
    public WebElement passWord;

    @FindBy(xpath = "//input[@value='Create']")
    public WebElement createBtn;

    @FindBy(xpath = "//input[@id='search-field']")
    public WebElement searchBtn;








}