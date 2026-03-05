package pageClass;

import utility.CommonFunctionsClass;

public class productPage extends CommonFunctionsClass {
    CommonFunctionsClass cf=new CommonFunctionsClass();

    public void productAssertion(){
        String productName="//div[@id='content']";
        cf.assertion(productName,"Desktops");

    }

    public void selectProductFromAllVariations(){
        String product="//img[@title='HP LP3065']";
        cf.click(product);

    }
}
