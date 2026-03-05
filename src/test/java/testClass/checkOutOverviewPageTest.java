package testClass;

import org.testng.annotations.Test;
import pageClass.checkOutOverviewPage;
import utility.Baseclass;

public class checkOutOverviewPageTest extends Baseclass {
    checkOutPageTest copt=new checkOutPageTest();
    checkOutOverviewPage covp=new checkOutOverviewPage();

@Test
    public void shippingDetails() throws InterruptedException {
       copt.personalDetails();
       Thread.sleep(5000);
       covp.guestCheckout();
       Thread.sleep(5000);
       covp.billingDetails();
       Thread.sleep(5000);
       covp.address();
       Thread.sleep(5000);
       covp.deliveryDetails();
       Thread.sleep(5000);
       covp.commentOnDeliveryMethod();
       Thread.sleep(5000);
       covp.paymentMethod();
       Thread.sleep(5000);
       covp.confirmOrder();
    }
}
