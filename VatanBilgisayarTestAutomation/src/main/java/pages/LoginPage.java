package pages;

import base.BaseTest;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LoginPage extends BaseTest {

    @Step("Email Alanı Doldurulur")
    public LoginPage sendKeysEmail(String text) {
        driver.findElement(By.id("email")).sendKeys(text);
        return this;
    }

    @Step("Parola Alanı Doldurulur.")
    public LoginPage sendKeysPassword(String password) {
        driver.findElement(By.id("pass")).sendKeys(password);
        return this;
    }

    @Step("Giriş Yap Butonuna Tıklanır.")
    public LoginPage clickLoginButton() {
        sleep(1);
        driver.findElement(By.id("login-button")).click();
        return this;
    }

    @Step("Yanlış Şifre Hata Mesajı Alınır.")
    public String getErrorMessage() {
        String hataMesaji = driver.findElement(By.cssSelector("[class='alert-danger pad-10']")).getText();
        screenshot();
        return hataMesaji;
    }

    @Step("Boş Şifre Hata Mesajı Alınır.")
    public String getErrorMessageFreePassword() {
        String hataMesaji = driver.findElement(By.id("pass-error")).getText();
        screenshot();
        return hataMesaji;
    }

    @Step("Email Hata Mesajı Alınır.")
    public String getErrorMessageFreeEmail() {
        String hataMesaji = driver.findElement(By.id("email-error")).getText();
        screenshot();
        return hataMesaji;
    }

    @Step("Email Alanı İçeriği Temizlenir.")
    public LoginPage clearEmail() {
        driver.findElement(By.id("email")).clear();
        return this;
    }

    @Step("Password Alanı İçeriği Temizlenir.")
    public LoginPage clearPassword() {
        driver.findElement(By.id("pass")).clear();
        return this;
    }

}
