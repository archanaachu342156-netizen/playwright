import com.microsoft.playwright.*;
public class DropdownExample{
    void checkDropDown()
    {
        try(Playwright playwright=Playwright.create()){
            Browser browser=playwright.chromium().launch(new
BrowserType.LaunchOptions().setHeadless(false));
            Page page=browser.newPage();
            page.navigate("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_select");
            page.frameLocator("iframe#iframeResult").locator("select").selectOption("saab");
            System.out.println("Dropdown option selected!");
            browser.close();
        }
    }
    public static void main(String[]args){
        DropdownExample obj=new DropdownExample();
        obj.checkDropDown();
    }
}
            
            
           
            
      