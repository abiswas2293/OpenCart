package testClass;

import org.testng.annotations.Test;
import pageClass.checkOutPage;
import utility.Baseclass;

public class checkOutPageTest extends Baseclass {
    checkOutPage cop=new checkOutPage();
    productDetailsPageTest pdpt=new productDetailsPageTest();


    @Test
    public void personalDetails() throws InterruptedException {
        pdpt.productAddToCart();
        Thread.sleep(3000);
        cop.selectShippingAddressButton();
        cop.selectCountry();
        cop.selectState();
        cop.selectPostCode();
        cop.selectCheckoutButton();
    }
}
