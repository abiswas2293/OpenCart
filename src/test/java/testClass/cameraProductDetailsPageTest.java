package testClass;

import org.testng.annotations.Test;
import pageClass.productDetailsPage;
import utility.Baseclass;

public class cameraProductDetailsPageTest extends Baseclass {
    productDetailsPage pdp=new productDetailsPage();
    cameraHomePageTest chpt=new cameraHomePageTest();

    @Test
    public void cameraAddToCart(){
        chpt.selectCameraFromCategory();
        pdp.cameraAddToCart();
        pdp.GoToCart();
        pdp.viewCart();

    }
}
