package tests.base;
import framework.clients.configManager;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    @BeforeClass
    public  void setup(){
        RestAssured.baseURI=configManager.getProperty("base.url");
    }


}
