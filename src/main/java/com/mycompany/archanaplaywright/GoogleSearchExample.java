import com.microsoft.playwright.*;
public class GoogleSearchExample {
    void search(){
        try(Playwright playwright=Playwright.create()){
            Browser browser=playwright.chromium().launch(new
BrowserType.LaunchOptions().setHeadless(false));
            Page page=browser.newPage();
            page.navigate("https://www.google.com");
            page.fill("input[name='q']","Playwright java");
            page.keyboard().press("Enter");
            page.waitForSelector("h3");
            String firstResult=page.textContent("h3");
            System.out.println("First result:"+firstResult);
            browser.close();
        }
    }
    public static void main(String[]args){
        GoogleSearchExample gs=new GoogleSearchExample();
        gs.search();
    }
}
        
