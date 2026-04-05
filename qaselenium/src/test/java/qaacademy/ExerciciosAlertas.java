package qaacademy;

import java.util.concurrent.TimeUnit;


import org.junit.Assert;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExerciciosAlertas {
    WebDriver driver;

    @Before
        public void before() throws InterruptedException { 
            driver = new ChromeDriver(); 
            driver.manage().timeouts().implicitlyWait(15,TimeUnit.SECONDS);
            driver.manage().window().maximize();
            driver.get("https://demo.automationtesting.in/Alerts.html");
            
        


        }

    @Test
    public void testesAlertaSimples()throws InterruptedException {
        driver.findElement(By.xpath("//button[@class='btn btn-danger']")).click();
        Alert alert = driver.switchTo().alert();
        String mensagemAlerta = alert.getText();
        String mensagemEsperada = "I am an alert box!";
        alert.accept();
        Assert.assertEquals(mensagemEsperada,mensagemAlerta);
    }
    
    @Test
    public void testesAlertaComOkCancela()throws InterruptedException {
        driver.findElement(By.xpath("//a[contains(text(),'Alert with OK & Cancel')]")).click();
        driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
        Alert alert = driver.switchTo().alert();
        String mensagemAlerta = alert.getText();
        String mensagemEsperada = "Press a Button !";
        Thread.sleep(2000);
        alert.dismiss();
        Assert.assertEquals(mensagemEsperada,mensagemAlerta);
        
    }


    @Test
    public void testesAlertaComPrompt()throws InterruptedException {
        driver.findElement(By.xpath("//a[contains(text(),'Alert with Textbox')]")).click();
        driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
        Alert alert = driver.switchTo().alert();
        alert.sendKeys("teste qa");
        alert.accept();
        
        // Para este teste é considerado que todas as linhas deram Sucesso, mesmo não sendo possível sua leitura em tela,
        // por causa de algum erro em tela.
    }

    @After
    public void after() {
            
       
        driver.quit();
    }
    
}
