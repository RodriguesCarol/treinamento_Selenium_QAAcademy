package qaacademy;

import org.junit.AfterClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExerciciosSelenium {
    static WebDriver driver;
    
    
    
        @Test
        public void testeFormularioSelenium() throws InterruptedException {
        
        driver = new ChromeDriver(); 
        driver.get("https://demo.automationtesting.in/Register.html"); 
        Thread.sleep(5000); // espera 3 segundos
        driver.findElement(By.xpath("//*[@placeholder='First Name']")).sendKeys("Flavio"); // insere o nome
        driver.findElement(By.xpath("//*[@placeholder='Last Name']")).sendKeys("Dias"); // insere o nome
        driver.findElement(By.xpath("//*[@id='basicBootstrapForm']/div[2]/div/textarea")).sendKeys("Av.Paulista"); // insere o nome
        driver.findElement(By.xpath("//*[@ng-model='EmailAdress']")).sendKeys("FlavioDias@Qacademy.com"); // insere o nome
        driver.findElement(By.xpath("//*[@ng-model='Phone']")).sendKeys("11912345698"); // insere o nome


    
    }

    @AfterClass
    public static void after() throws InterruptedException{
            
        Thread.sleep(3000);
        driver.quit();
    }
    
}

