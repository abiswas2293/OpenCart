package testClass;

import org.testng.annotations.Test;
import pageClass.homePage;
import utility.Baseclass;

public class tabletHomePageTest extends Baseclass {
    homePage hp=new homePage();

    @Test
    public void selectTabletFromMenu(){
        hp.selectTabletsCategoryFromMenu();
    }
}
