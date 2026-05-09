package usingdiff.com;

import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class UsinghashMap {

    @Test
    public void createUser(){
        HashMap<String,String> data=new HashMap<>();
        data.put("id","34");
        data.put("name","bharatehsh");
        data.put("email","bharatehsh001@gmail.com");


        given()
                .header("content-type","application/json")
                .body(data)
                .when()
                .post("https://jsonplaceholder.typicode.com/users")
                .then().statusCode(201).log().all();

    }

}
