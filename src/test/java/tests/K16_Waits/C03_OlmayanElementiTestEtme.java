package tests.K16_Waits;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.ReusableMethods;
import utilities.TestBase_Each;

import java.sql.ResultSet;
import java.time.Duration;


public class C03_OlmayanElementiTestEtme extends TestBase_Each {

    @Test
    public void test01(){

        /*
            Olmayan veya gorunmeyen bir WebElementi test etmek icin
            olusacak exception'i belirleyip
            exception olusmasini TESTIN PASSED olmasi icin bir basamak yapmaliyiz

            exception olusmamasi durumunda ise TEST FAILED olmalidir
         */

        driver.get("https://ebys.kosgeb.gov.tr/auth/login");

        //1. https://the-internet.herokuapp.com/dynamic_controls adresine gidin.
        //driver.get("https://the-internet.herokuapp.com/dynamic_controls");
        driver.findElement(By.xpath("//*[@name='username']")).sendKeys("C1297");
        driver.findElement(By.xpath("//*[@name='password']")).sendKeys("ym7536M+++");
        driver.findElement(By.xpath("(//*[.=' Giriş Yap '])[2]")).click();
        ReusableMethods.bekle(4);
        driver.findElement((By.xpath("//*[@formcontrolname='inpCode']"))).sendKeys("258619");
        ReusableMethods.bekle(4);
        driver.findElement(By.xpath("//*[@type='submit' and @class='btn btn-success mr-2']")).click();
        driver.findElement(By.xpath("//*[.='Gelen Evrak']")).click();

        while (true) {
            ReusableMethods.bekle(1);
            driver.findElement(By.xpath("(//a[@mattooltip='Önizleme'])[1]")).click();
            ReusableMethods.bekle(3);
            driver.findElement(By.xpath("//a[contains(@class, 'btn-danger') and normalize-space()='Kapat']")).click();
            ReusableMethods.bekle(1);

   /*         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

            WebElement spanEl = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//div[contains(@class,'textLayer')]/span[normalize-space()='Sayı']/following-sibling::span[starts-with(normalize-space(), 'E-')][1]")
                    )
            );

    */
            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

// 1. Elementi bul ve görünür olmasını bekle
            WebElement inputElementi = wait1.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("(//input[@placeholder='En az 3 karakter giriniz...'])[1]")));

            JavascriptExecutor js = (JavascriptExecutor) driver;
            String okunanRakam = (String) js.executeScript("return arguments[0].value;", inputElementi);

            String tamMetin = okunanRakam.trim(); // Örn: E-16270805-903.02-800832
            String[] parcalar = tamMetin.split("-");

            if (parcalar.length >= 2) {
                // parcalar[0] -> "E"
                // parcalar[1] -> "16270805"
                // parcalar[2] -> "903.02" (2. ve 3. tire arası)
                String ikinciUcuncuArasi = parcalar[0];
                System.out.println("2. ve 3. tire arası: " + ikinciUcuncuArasi);
            } else {
                System.out.println("Beklenen formatta tire bulunamadı: " + tamMetin);
            }

            driver.findElement(By.xpath("(//*[@placeholder='En az 3 karakter giriniz...'])[2]")).sendKeys(parcalar[0].trim());
            ReusableMethods.bekle(2);

            WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(20));


            try {
                // İlk değerle sonuç çıkarsa tıkla
                wait2.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='mat-option-text']/span"))).click();
            } catch (TimeoutException e) {
                // Sonuç çıkmazsa (TimeoutException alınırsa) alanı temizle ve 929 gönder
                driver.findElement(By.xpath("(//*[@placeholder='En az 3 karakter giriniz...'])[2]")).clear();
                driver.findElement(By.xpath("(//*[@placeholder='En az 3 karakter giriniz...'])[2]")).sendKeys("929");
                ReusableMethods.bekle(2);

                // 929 yazıldıktan sonra çıkan seçeneğe tıkla
                wait2.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='mat-option-text']/span"))).click();
            }

            driver.findElement(By.xpath("(//*[.='Gereği için bilgi aldım.'])[1]")).click();
            ReusableMethods.bekle(2);
            driver.findElement(By.xpath("(//*[.='Evrakı Kapat'])[1]")).click();
            ReusableMethods.bekle(2);
        }












    }

}
