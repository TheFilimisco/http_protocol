import java.net.MalformedURLException;
import java.net.URL;

public class Main {
    public static void main(String[] args)  {
        try {
            URL myUrl = new URL("http://example.com/");
        } catch (MalformedURLException e) {
            System.out.println("Malformed URL:" + e.getMessage());
        }

        testUrl("http://example.com");
        testUrl("https://google.com");
        testUrl(null);


        // Construction URL
        try {
            URL myUrl = new URL("http", "example.com",80,"/pages/page1.html");
            System.out.println("URL:" + myUrl.toString());
        } catch (MalformedURLException e) {
            System.out.println("Malformed URL:" + e.getMessage());
        }

        try {
            URL myUrl = new URL("https", "localhost.com",5500,"/pages/page1.html");
            System.out.println("URL:" + myUrl.toString());
        } catch (MalformedURLException e) {
            System.out.println("Malformed URL:" + e.getMessage());
        }


    }

    public static void testUrl(String url) {
        try {
            URL myUrl = new URL(url);
            System.out.println("Succes:  Created a URL -> " + myUrl.toString());
        } catch (MalformedURLException e) {
            System.out.println("Malformed URL:" + e.getMessage());
        }
    }
}





