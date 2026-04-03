package qaacademy;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrincipaisComandosSelenium {
    @Test

    public void testeSeleniumClick() throws InterruptedException {
        
        WebDriver driver = new ChromeDriver(); // estanciando o driver 
        driver.get("https://qaacademy.com.br"); // chamando o objeto driver 
        Thread.sleep(5000); // espera 3 segundos
        driver.findElement(By.xpath("//button[contains(text(),'Aceitar')]")).click(); // clicar no botão cookies
        Thread.sleep(1000);;; // espera 1 segundos
        driver.findElement(By.xpath("//*[@id='img_1_comp-k0wqferu']")).click();// clicar no ícone linkedin

    
    }

    @Test

    public void testeSeleniumEnviarTextosParaTela() throws InterruptedException {
        
        WebDriver driver = new ChromeDriver(); // estanciando o driver (abre browser)
        driver.get("https://qaacademy.com.br"); // chamando o objeto driver (abre url)
        Thread.sleep(5000); // espera 3 segundos
        driver.findElement(By.xpath("//button[contains(text(),'Aceitar')]")).click(); // clicar no botão cookies
        Thread.sleep(1000); // espera 1 segundos
        driver.findElement(By.xpath("//*[@placeholder='Nome']")).click(); // Seleciona o nome
        driver.findElement(By.xpath("//*[@placeholder='Nome']")).sendKeys("Flavio Dias"); // insere o nome
        driver.findElement(By.xpath("//*[@placeholder='Email']")).click(); // Seleciona o email
        driver.findElement(By.xpath("//*[@placeholder='Email']")).sendKeys("QaAcademy@gmail.com"); // insere o email
        driver.findElement(By.xpath("//*[@id=\"comp-k37gdiro\"]/button")).click(); // Seleciona o email

    
    }
    
}
