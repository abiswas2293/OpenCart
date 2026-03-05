package pageClass;

import locators.homePageLocators;
import utility.CommonFunctionsClass;

public class homePage extends CommonFunctionsClass {
    CommonFunctionsClass cf=new CommonFunctionsClass();
    homePageLocators hpl=new homePageLocators();

    public void selectDesktopCategoryFromMenu(){
        cf.click(hpl.selectCategoryFromMenuLocator("Desktops"));
    }
    public void selectDesktopVariation(){
        cf.click(hpl.variationFromCategory("Show ALL Desktops"));

    }

    public void selectTabletsCategoryFromMenu(){
        cf.click(hpl.selectCategoryFromMenuLocator("Tablets"));
    }

    public void selectCameraCategoryFromMenu(){
        cf.click(hpl.selectCategoryFromMenuLocator("Cameras"));
    }





}
