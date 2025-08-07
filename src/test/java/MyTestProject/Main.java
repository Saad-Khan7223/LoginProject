package MyTestProject;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.*;
public class Main {
    public static  void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();

//        driver.get("https://www.google.com");
//        driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("abc");
//        driver.findElement(By.xpath("//textarea[@id='APjFqb']")).click();
        LoginPage login=new LoginPage(driver);
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(15000);
        login.login();
        Thread.sleep(15000);
        login.logOut();
        Thread.sleep(15000);
        login.testLogoutSucessFully();




    }
}
