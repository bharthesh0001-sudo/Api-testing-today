package day1;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class HttpReuest {

    void  getUser(){
         given()

                .header("content-type","application/json")

                .when()
                .get("https://jsonplaceholder.typicode.com/users/1")
       // System.out.println(re.statusCode());
       // System.out.println(re.asPrettyString());

                .then()
                .statusCode(200)

                .log().all();

    }

    public static void main(String[] args) {
        HttpReuest hr=new HttpReuest();
       hr.getUser();

    }

}
