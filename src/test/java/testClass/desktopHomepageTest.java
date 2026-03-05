package testClass;

import org.testng.annotations.Test;
import pageClass.homePage;
import utility.Baseclass;

public class desktopHomepageTest extends Baseclass {
    homePage hp=new homePage();

    @Test
    public void selectMenu() throws InterruptedException {
        hp.selectDesktopCategoryFromMenu();
        hp.selectDesktopVariation();


    }
}
