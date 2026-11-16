package UserData;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class userData {
    private static Properties props = new Properties();

    static {
        try {
           // props.load(new FileInputStream("src/test/java/UserData/users.properties"));
            props.load(new FileInputStream("src/test/resources/users.properties"));
			props.load(new FileInputStream("src/test/resources/extent.properties"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getUsername(String userKey) {
        return props.getProperty(userKey + ".username");
    }

    public static String getPassword(String userKey) {
        return props.getProperty(userKey + ".password");
    }
}