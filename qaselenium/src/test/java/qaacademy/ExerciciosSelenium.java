package qaacademy;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertTrue;

import java.util.concurrent.TimeUnit;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ExerciciosSelenium {
    static WebDriver driver;

        @Before
        public void before() throws InterruptedException { 
            driver = new ChromeDriver(); 
            driver.manage().timeouts().implicitlyWait(15,TimeUnit.SECONDS);
            driver.manage().window().maximize();
            driver.get("https://demo.automationtesting.in/Register.html");
            
        


        }
    
    
    
        @Test
        public void testeFormularioSelenium() throws InterruptedException {
        driver.findElement(By.xpath("//*[@placeholder='First Name']")).sendKeys("Flavio"); // insere o nome
        driver.findElement(By.xpath("//*[@placeholder='Last Name']")).sendKeys("Dias"); // insere o nome
        driver.findElement(By.xpath("//*[@id='basicBootstrapForm']/div[2]/div/textarea")).sendKeys("Av.Paulista"); // insere o nome
        driver.findElement(By.xpath("//*[@ng-model='EmailAdress']")).sendKeys("FlavioDias@gmail.com"); // insere o nome
        driver.findElement(By.xpath("//*[@ng-model='Phone']")).sendKeys("1191234569"); // insere o nome

        // SELECIONANDO O RADIO BUTTON
        driver.findElement(By.xpath("//*[@ng-model='radiovalue' and @value='Male']")).click();
        Assert.assertTrue("Elemento não selecionado",
                  driver.findElement(By.xpath("//*[@ng-model='radiovalue' and @value='Male']")).isSelected());
        
        // CHEKBOX
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@value='Movies']")).click();
        Assert.assertTrue("CheckBox não selecionado",
                  driver.findElement(By.xpath("//input[@value='Movies']")).isSelected());
        
        // SELCIONAR UMA LISTA
        driver.findElement(By.xpath("//div[@id='msdd']")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//a[contains(text(),'Ukrainian')]")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//a[contains(text(),'Portuguese')]")).click();
        boolean linguagemUkrainianSelecionada = driver
        .findElement(
            By.xpath("//div[contains(@class,'ui-autocomplete-multiselect-item') and normalize-space()='Ukrainian']")).isDisplayed();
        boolean linguagemPortugueseSelecionada = driver
        .findElement(
            By.xpath("//div[contains(@class,'ui-autocomplete-multiselect-item') and normalize-space()='Portuguese']")).isDisplayed();
        
        Assert.assertTrue(linguagemUkrainianSelecionada && linguagemPortugueseSelecionada);
        

        //LISTAS DO TIPO OPTION

        Select selectObject  = new Select(driver.findElement(By.xpath("//select[@id='Skills']")));
        selectObject.selectByVisibleText("Java");

        driver.findElement(By.xpath("//span[@role='combobox']")).click();
        driver.findElement(By.xpath("//li[contains(text(),'United States of America')]")).click();

        Select selectAnoAniversario = new Select(driver.findElement(By.xpath("//select[@id='yearbox']")));
        selectAnoAniversario.selectByVisibleText("1988");

        Select selectMes = new Select(driver.findElement(By.xpath("//select[@placeholder='Month']")));
        selectMes.selectByVisibleText("April");

        Select selectDia = new Select(driver.findElement(By.xpath("//select[@id='daybox']")));
        selectDia.selectByVisibleText("15");

        driver.findElement(By.xpath("//input[@id='firstpassword']")).sendKeys("Teste");

        driver.findElement(By.xpath("//input[@id='secondpassword']")).sendKeys("teste");

        driver.findElement(By.xpath("//button[@id='submitbtn']")).click();

        
    }

    @AfterClass
    public static void after() throws InterruptedException{
            
       
        driver.quit();
    }
    
}

