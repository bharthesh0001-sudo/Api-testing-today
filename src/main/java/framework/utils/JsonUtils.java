package framework.utils;
import com.fasterxml.jackson.databind.ObjectMapper;
//import io.restassured.mapper.ObjectMapper;

public class JsonUtils {

    private static final ObjectMapper mapper=new ObjectMapper() ;
    public static  String convertToJson(Object obj)
        throws  Exception{
        return  mapper.writeValueAsString(obj);
    }


}
