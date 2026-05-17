package tests.api;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import tests.base.BaseTest;
import tests.base.UserService;
import tests.data.TestDataProvider;
import tests.validators.ResponseValidator;

public class UserApiTest extends BaseTest {

    UserService userService=new UserService();
    @Test(dataProvider = "UserData",dataProviderClass = TestDataProvider.class)

    public void createUserTest(String name,String job){
        Response response=userService.createUser(name,job);
        response.prettyPrint();

        ResponseValidator.validateStatuscode(response,201);

    }

}
