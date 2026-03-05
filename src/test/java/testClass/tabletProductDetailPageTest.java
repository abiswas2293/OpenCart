package testClass;

import org.testng.annotations.Test;
import pageClass.productDetailsPage;
import utility.Baseclass;

public class tabletProductDetailPageTest extends Baseclass {
    productDetailsPage pdp=new productDetailsPage();
    tabletHomePageTest tht=new tabletHomePageTest();

    @Test
    public void tabletAddToCart(){
    tht.selectTabletFromMenu();
    pdp.tabletAddToCart();
    pdp.GoToCart();
    pdp.viewCart();

    }
}

