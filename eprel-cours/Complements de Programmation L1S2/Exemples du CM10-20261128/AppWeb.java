import java.net.*;
import java.io.*;

public class AppWeb {
    public static void main(String[] args) throws Exception {
        // URL url = new URL("https://lacl.fr/~alecoent/cpw/exemple/page1.html");

        URI uri = new URI("https://lacl.fr/~alecoent/cpw/exemple/page1.html");
        URL url = uri.toURL();

        URLConnection urlConnection = url.openConnection();
        InputStream is = urlConnection.getInputStream();
        // InputStream is = url.openStream();
        BufferedReader br = new BufferedReader(new InputStreamReader(is));
        String line = null;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        br.close();
        System.out.println(line);

    }
}
