import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ReadURL {
    public static void main(String[] args) throws Exception {
        URL oracle = new URL("https://www.oracle.com/");
        BufferedReader in = new BufferedReader(new InputStreamReader(oracle.openStream()));

            Pattern pattern = Pattern.compile("^<div\s+[^>]+>",Pattern.CASE_INSENSITIVE);

        String inputLine;
        while ((inputLine = in.readLine()) != null) {
            Matcher matcher = pattern.matcher(inputLine);
            if (matcher.find()) {
                System.out.println(inputLine);
            }
        }
        in.close();
    }
}
