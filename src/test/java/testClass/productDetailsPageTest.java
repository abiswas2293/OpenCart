package testClass;

import org.testng.annotations.Test;
import pageClass.productDetailsPage;
import pageClass.productPage;
import utility.Baseclass;

public class productDetailsPageTest extends Baseclass {
    productDetailsPage pdp=new productDetailsPage();
    productPageTest ppt=new productPageTest();
@Test
    public void productAddToCart() throws InterruptedException {
        ppt.selectProduct();
        pdp.addToCart();
        pdp.GoToCart();
        Thread.sleep(2000);
        pdp.viewCart();
    }
}
