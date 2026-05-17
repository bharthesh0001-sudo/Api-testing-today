package framework.clients;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class configManager {

    private  static Properties properties=new Properties();

    static {
        try {
            FileInputStream fid=new FileInputStream("src/main/resources/config/qa.properties");
            properties.load(fid);

        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
    public static String getProperty(String key){
        return  properties.getProperty(key);
    }

}
