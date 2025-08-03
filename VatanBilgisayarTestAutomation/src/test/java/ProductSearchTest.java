import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.MainPage;

public class ProductSearchTest extends BaseTest {

    MainPage mainPage = new MainPage();
    LoginPage loginPage = new LoginPage();

    @Test(description = "TP001 - Basarili Arama")
    public void BasariliUrunArama() {
        loginPage.sendKeysEmail(email)
                .sendKeysPassword(password)
                .clickLoginButton();

        sleep(2);
        assertEquals(mainPage.getAccountInfo(), "Hesabım");

        mainPage.sendKeysProduct("Asus Rog")
                .clickSeachBotton();

        sleep(1);
        boolean result = mainPage.getProductTitleInfo("Asus Rog");
        Assert.assertTrue(result, "Arama sonucu ürünler arama kriterine uymuyor!");

    }

    @Test(description = "TP002 - Bos Arama Kontrolu")
    public void BosAramaKontrolu() {
        loginPage.sendKeysEmail(email)
                .sendKeysPassword(password)
                .clickLoginButton();

        sleep(2);
        assertEquals(mainPage.getAccountInfo(), "Hesabım");

        mainPage.clickSeachBotton();

        sleep(1);
        assertEquals(mainPage.getErrorMesageFreeSearch(), "En az 2 karakter girmelisiniz.");
    }

    @Test(description = "TP003 - Anlamsız Ürün Aramak")
    public void GecersizAramaKontrolu() {
        loginPage.sendKeysEmail(email)
                .sendKeysPassword(password)
                .clickLoginButton();

        sleep(2);
        assertEquals(mainPage.getAccountInfo(), "Hesabım");

        mainPage.sendKeysProduct("cmgndz")
                .clickSeachBotton();

        sleep(1);
        assertEquals(mainPage.getErrorMessageInvalidProduct(), "ARADIĞINIZ KRİTERLERE\nUYGUN ÜRÜN BULUNAMADI.");

    }

}
