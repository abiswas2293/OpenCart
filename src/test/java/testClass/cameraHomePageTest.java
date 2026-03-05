package testClass;

import org.testng.annotations.Test;
import pageClass.homePage;
import utility.Baseclass;

public class cameraHomePageTest extends Baseclass {
    homePage hp=new homePage();

    @Test
    public void selectCameraFromCategory(){
        hp.selectCameraCategoryFromMenu();
    }
}
