package locators;

public class homePageLocators {
    public String selectCategoryFromMenuLocator(String categoryName){
        return "//a[text()='"+categoryName+"']";
    }

   public String variationFromCategory(String variation) {
     return  "//a[text()='"+variation+"']";
   }
}
