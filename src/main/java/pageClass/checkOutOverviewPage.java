package pageClass;

import utility.CommonFunctionsClass;

public class checkOutOverviewPage extends CommonFunctionsClass {
    CommonFunctionsClass cf=new CommonFunctionsClass();

    public void guestCheckout(){
        String radioButtonForGuest="//input[@value='guest']";
        String continueButton="//input[@id='button-account']";
        cf.click(radioButtonForGuest);
        cf.click(continueButton);
    }

    public void billingDetails(){
        String firstName="//input[@name='firstname']";
        String lastName="//input[@name='lastname']";
        String email="//input[@id='input-payment-email']";
        String telephone="//input[@id='input-payment-telephone']";
        cf.typeText(firstName,"AB");
        cf.typeText(lastName,"XY");
        cf.typeText(email,"abc@gmail.com");
        cf.typeText(telephone,"123456789");
    }

    public void address(){
        String address1="//input[@id='input-payment-address-1']";
        String city="//input[@id='input-payment-city']";
        String postcode="//input[@id='input-payment-postcode']";
        String checkbox="//input[@name='shipping_address']";
        String continueButton="//input[@id='button-guest']";
        String selectRegion="//select[@name='zone_id']";

        cf.typeText(address1,"asdf");
        cf.typeText(city,"sadfg");
        cf.typeText(postcode,"123456");
        cf.dropDown(selectRegion,"Essex");
        cf.click(checkbox);
        cf.click(continueButton);

    }

    public void deliveryDetails(){
        String customerFirstName="//input[@id='input-shipping-firstname']";
        String customerLastName="//input[@id='input-shipping-lastname']";
        String address="//input[@id='input-shipping-address-1']";
        String city="//input[@id='input-shipping-city']";
        String postCode="//input[@id='input-shipping-postcode']";
        String country="//select[@id='input-shipping-country']";
        String region="//select[@id='input-shipping-zone']";
        String continueButton="//input[@id='button-guest-shipping']";

        cf.typeText(customerFirstName,"AB");
        cf.typeText(customerLastName,"XY");
        cf.typeText(address,"asdf");
        cf.typeText(city,"sadfg");
        cf.typeText(postCode,"123456");
        cf.dropDown(country,"United Kingdom");
        cf.dropDown(region,"Essex");
        cf.click(continueButton);



    }



    public void commentOnDeliveryMethod(){
        String comment="//textarea[@name='comment']";
        String continueButton="//input[@id='button-shipping-method']";
        cf.typeText(comment,"No comment");
        cf.click(continueButton);
    }

    public void paymentMethod(){
        String checkBoxForTermsAndCondition="//input[@name='agree']";
        String comment="//textarea[text()='no cooment']";
        String continueButton="//input[@id='button-payment-method']";
       // cf.typeText(comment,"No Comment");
        cf.click(checkBoxForTermsAndCondition);
        cf.click(continueButton);
    }

    public void confirmOrder(){
        String confirmButton="//input[@value='Confirm Order']";
        cf.click(confirmButton);
    }
}
