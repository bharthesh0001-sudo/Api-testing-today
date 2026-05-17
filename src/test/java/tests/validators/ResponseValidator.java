package tests.validators;

import io.restassured.response.Response;

import static org.testng.AssertJUnit.assertEquals;

public class ResponseValidator {

    public  static  void validateStatuscode(Response response,int expectedCode){
        assertEquals(response.getStatusCode(),expectedCode);




    }
}
