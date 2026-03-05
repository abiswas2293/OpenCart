package pageClass;

import locators.productDetailsPageLocator;
import utility.CommonFunctionsClass;

public class productDetailsPage extends CommonFunctionsClass {
    CommonFunctionsClass cf=new CommonFunctionsClass();
    productDetailsPageLocator pdl=new productDetailsPageLocator();

    public void correctProductAssertion(){
        String product="//h1[text()='HP LP3065']";
        cf.assertion(product,"HP LP3065");
    }
    public void addToCart(){
        String addCartButton="//button[text()='Add to Cart']";
        cf.click(addCartButton);

    }

    public void tabletAddToCart(){
        cf.click(pdl.tabletAddtoCart);

    }
    public void cameraAddToCart(){
        cf.click(pdl.cameraAddToCart);
    }

    public void GoToCart(){
        String cartButton="//span[@id='cart-total']";
        cf.click(cartButton);
    }

    public void viewCart(){
        String viewCartButton="//strong[text()='View Cart']";
        cf.click(viewCartButton);
    }
}
