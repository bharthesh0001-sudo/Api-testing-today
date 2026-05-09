package day1;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreatUser {

    @Test
    public  void creatUser(){


        String requestbody= """
    {
                 "name": "Bharthesh",
                          "username": "bharath",
                          "email": "bharath@gmail.com"
    
    
    }""";
    given()
            .header("content-type","application/json")
            .body(requestbody)
            .when()
            .post("https://jsonplaceholder.typicode.com/users")
            .then()
            .statusCode(201)
            .log().all();

              

    }
    @Test
    public void updateUser(){



        String requestbody= """
    {
                 "name": "Updated-Bharthesh",
                          "username": "Updated-user",
                          "email": "Updatedgmail.com"
    
    
    }""";
        given()
                .header("content-type","application/json")
                .body(requestbody)
                .when()
                .put("https://jsonplaceholder.typicode.com/users/1")
                //.post("https://jsonplaceholder.typicode.com/users")
                .then()
                .statusCode(200)
                .log().all();


    }
    @Test
    public  void partialUpdate(){
        String requestbody= """
    {
                   "email": "Harshithagowda@gmail.com"
    
    
    }""";
        given()
                .header("content-type","application/json")
                .body(requestbody)
                .when()
                .patch("https://jsonplaceholder.typicode.com/users/1")
                .then()
                .statusCode(200)
                .log().all();



    }

    @Test
    public  void getUserNew(){

        given()
                .when()
                .get("https://jsonplaceholder.typicode.com/users/1")
                .then()
                .log().all();

    }


}
