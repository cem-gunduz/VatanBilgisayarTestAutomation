import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.MainPage;

public class LoginTest extends BaseTest {

    LoginPage loginPage = new LoginPage();
    MainPage mainPage = new MainPage();

    @Test(description = "T001 - Basarili Kullanici Girisi")
    public void BasariliGiris() {

        loginPage.sendKeysEmail(email)
                .sendKeysPassword(password)
                .clickLoginButton();

        sleep(2);
        assertEquals(mainPage.getAccountInfo(), "Hesabım");
    }

    @Test(description = "T002 - Basarisiz Kullanici Girisi")
    public void BasarisizGiris() {

        loginPage.sendKeysEmail(email)
                .sendKeysPassword("24")
                .clickLoginButton();

        sleep(1);
        assertEquals(loginPage.getErrorMessage(), "Hatalı Mail veya Şifre Girişi !!!");
    }

    @Test(description = "T003 - Bos Karakter Kontrolu ")
    public void BosKarakterKontrolu() {

        loginPage.clickLoginButton();

        assertEquals(loginPage.getErrorMessageFreeEmail(), "E-Posta alanı boş geçilemez");
        assertEquals(loginPage.getErrorMessageFreePassword(), "Şifre alanı boş geçilemez");

        loginPage.sendKeysEmail(email)
                .clickLoginButton();

        assertEquals(loginPage.getErrorMessageFreePassword(), "Şifre alanı boş geçilemez");

        loginPage.sendKeysPassword(password)
                .clearEmail()
                .clickLoginButton();

        assertEquals(loginPage.getErrorMessageFreeEmail(), "E-Posta alanı boş geçilemez");

    }

    @Test(description = "T004 - Min Karakter Kontrolu ")
    public void MinKarakterKontrolu() {

        loginPage.sendKeysEmail("cem")
                .sendKeysPassword(password)
                .clickLoginButton();

        assertEquals(loginPage.getErrorMessageFreeEmail(), "Geçersiz e-posta adresi");

        loginPage.clearEmail()
                .clearPassword()
                .sendKeysEmail(email)
                .sendKeysPassword(password)
                .clickLoginButton();

        sleep(3);

        assertEquals(mainPage.getAccountInfo(), "Hesabım");
    }
}
