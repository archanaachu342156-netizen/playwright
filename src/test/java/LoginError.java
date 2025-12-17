 
import com.mycompany.archanaplaywright.LoginPage;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
public class LoginError extends BaseTest {
    @Test
    void testFailLogin(){
        LoginPage loginPage=new LoginPage(page);
        loginPage.navigate();
        loginPage.login("admin","admin89");
        page.waitForTimeout(1000);
        System.out.println("url:"+page.url());
        assertTrue(page.url().equals("http://127.0.0.1:5000/"));
    }
}
    
    

