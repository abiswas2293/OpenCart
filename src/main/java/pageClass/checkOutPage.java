package pageClass;

import utility.CommonFunctionsClass;

public class checkOutPage extends CommonFunctionsClass {
    CommonFunctionsClass cf=new CommonFunctionsClass();

    public void selectShippingAddressButton(){
        String shippingAddressButton="//a[text()='Estimate Shipping & Taxes ']";
        cf.click(shippingAddressButton);
    }

    public void selectCountry(){
        String countryButton="//select[@name='country_id']";
        cf.dropDown(countryButton,"United Kingdom");
    }
    public void selectState(){
        String stateButton="//select[@name='zone_id']";
        cf.dropDown(stateButton,"Essex");
    }
    public void selectPostCode(){
        String postCodeButton="//input[@name='postcode']";
        cf.typeText(postCodeButton,"234567");
    }
    public void selectCheckoutButton(){
        String checkOutButton="//a[text()='Checkout']";
        cf.click(checkOutButton);
    }


}
