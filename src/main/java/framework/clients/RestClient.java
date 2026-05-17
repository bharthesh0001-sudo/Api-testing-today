package framework.clients;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class RestClient {
    public static Response get(String endpoint){

        return given()
                .header("Content-type","application/json")
                .when()
                .get(endpoint);


    }public static  Response post(String endpoint,Object payload){
        return given()
                .header("Content-type","application/json")
                .body(payload)
                .when().post(endpoint);
    }
    public static  Response put(String endpoint,Object payload){
        return given()
                .header("Content-type","application/json")
                .body(payload)
                .when()
                .put(endpoint);

    }
    public static Response delete(String endpoint){
        return given()
                .header("Content-type","application/json")

                .when()
                .delete(endpoint);

    }
}
