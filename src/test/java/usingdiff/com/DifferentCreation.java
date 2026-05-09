package usingdiff.com;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DifferentCreation {

    @Test
    public void postUsinghash(){

       UsingPojo data2=new UsingPojo();
       data2.setName("bharathesh");
       data2.setLocation("bengaluru");
       String coursesArr[]={"c","java"};

       data2.setCourses(coursesArr);
        System.out.println(data2.getName());
        System.out.println(data2.getLocation());
        System.out.println(data2.getCourses());

        given()
                .header("content-type","application/json")
                .body(data2)
                .when()
                .post("https://jsonplaceholder.typicode.com/users")

                .then().statusCode(201)
                .body("name",equalTo("bharathesh"))
                .log().all();



    }
    @Test

    public void Updating(){
        HashMap<String,String> updatedata=new HashMap<>();

        updatedata.put("name","bharathesh Ts");
        updatedata.put("location","tumakur");

         Response update=given()
                .header("content-type","application/json")
                .body(updatedata)
                 .when()
                 .put("https://jsonplaceholder.typicode.com/users/1");

                 String actualvalidate=update.jsonPath().getString("name");
        Assert.assertEquals(actualvalidate,"bharathesh Ts");
        System.out.println(update.asPrettyString());






    }

}
