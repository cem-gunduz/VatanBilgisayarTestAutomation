package pages;

import base.BaseTest;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class MainPage extends BaseTest {

    @Step("Hesap Bilgisi Alınır.")
    public String getAccountInfo() {
        String accountText = driver.findElement(By.id("type")).getText();
        return accountText;
    }

    @Step("Ürün Arama Alanı Doldurulur")
    public MainPage sendKeysProduct(String product) {
        driver.findElement(By.id("navbar-search-input")).sendKeys(product);
        return this;
    }

    @Step("Ürün Arama Tıklanır.")
    public MainPage clickSeachBotton() {
        sleep(1);
        driver.findElement(By.cssSelector("[class='icon-search']")).click();
        return this;
    }

    @Step("Aranan Ürünleri Başlıkları")
    public boolean getProductTitleInfo(String productTitle) {

        List<WebElement> productTitles = driver.findElements(By.cssSelector("[class='product-list__product-name']"));
        String[] keywords = productTitle.toLowerCase().split(" ");
        boolean allMatch = true;

        for (WebElement product : productTitles) {
            String title = product.getText().toLowerCase();
            boolean containsAll = true;

            for (String key : keywords) {
                if (!title.contains(key)) {
                    containsAll = false;
                    break;
                }
            }
        }

        return allMatch;
    }

    @Step("Bos Arama Alanı Hata Mesajı Alınır")
    public String getErrorMesageFreeSearch() {
        String hataMesaji = driver.findElement(By.cssSelector("[class='alert-msg']")).getText();
        screenshot();
        return hataMesaji;
    }

    @Step("Gecersiz Urun Hata Mesajı Alınır")
    public String getErrorMessageInvalidProduct() {
        String hataMesaji = driver.findElement(By.tagName("h3")).getText();
        screenshot();
        return hataMesaji;
    }
}
