package MyTestProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;
    By name=new By.ByName("username");
    By password=new By.ByXPath("//input[@placeholder='Password']");
    By loginButton=new By.ByXPath("//button[normalize-space()='Login']");
    By dropDownMenu=new By.ByXPath("//span[@class='oxd-userdropdown-tab']");
    By logout=new By.ByXPath("//a[normalize-space()='Logout']");
    LoginPage(WebDriver driver){
        this.driver=driver;
            }
    public void login(){
        driver.findElement(name).sendKeys("Admin");
        driver.findElement(password).sendKeys("admin123");
        driver.findElement(loginButton).click();
    }
    public void logOut(){
        driver.findElement(dropDownMenu).click();
        driver.findElement(logout).click();
    }
    public void testLogoutSucessFully(){
        if(driver.getTitle().equals("OrangeHRM")){
            System.out.println("user Logout Sucessfully");
        }
        else{
            System.out.println("user not logout");
        }
    }
}
