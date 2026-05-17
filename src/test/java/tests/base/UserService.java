package tests.base;

import framework.clients.EndPoints;
import framework.clients.RestClient;
import framework.models.request.UserRequest;
import io.restassured.response.Response;

public class UserService {

    public Response createUser(String name ,String job){
        UserRequest request=new UserRequest(name,job);
        return RestClient.post(EndPoints.USERS,request);
    }

    public  static Response getUser(){
        return RestClient.get(EndPoints.USERS);
    }
}
