
package qaacademy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.junit.Test;

public class PrimeiroTeste {
   @Test
    public void aberturaBrowser(){
      
       
        WebDriver driver = new ChromeDriver();
        driver.get("https://qaacademy.com.br");

    }
}
