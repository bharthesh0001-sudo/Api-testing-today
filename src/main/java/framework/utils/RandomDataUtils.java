package framework.utils;

import java.util.UUID;

public class RandomDataUtils {
    public static String getRandomEmail(){
        return "user_"+ UUID.randomUUID()+"@gmail.com";
    }


}
