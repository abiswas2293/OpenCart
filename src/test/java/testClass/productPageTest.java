package testClass;

import org.testng.annotations.Test;
import pageClass.productPage;
import utility.Baseclass;

public class productPageTest extends Baseclass {
    desktopHomepageTest hpt=new desktopHomepageTest();
    productPage pp=new productPage();
@Test
    public void selectProduct() throws InterruptedException {
        hpt.selectMenu();
        pp.selectProductFromAllVariations();

    }
}
