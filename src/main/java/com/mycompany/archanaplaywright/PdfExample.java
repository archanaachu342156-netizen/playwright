package com.mycompany.archanaplaywright;
import com.microsoft.playwright.*;
import java.nio.file.Paths;
public class PdfExample {
    void makePdf()
    {
        try(Playwright playwright=Playwright.create()){
            Browser browser=playwright.chromium().launch(new
BrowserType.LaunchOptions().setHeadless(true));
            Page page=browser.newPage();
            page.navigate("http://127.0.0.1:5000/Login");
            page.pdf(new Page.PdfOptions().setPath(Paths.get("example.pdf")).setFormat("A4"));
            browser.close();
        }
    }
    public static void main(String[]args){
        PdfExample pdf=new PdfExample();
        pdf.makePdf();
    }
}
        
    
    

