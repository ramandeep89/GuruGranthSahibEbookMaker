package top.bagadbilla;

import com.fasterxml.jackson.databind.ObjectMapper;
import top.bagadbilla.model.Ang;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class CacheBuilder {
    private static final int WAIT = 800;
    private static final Properties properties = new Properties();
    static {
        try {
            properties.load(EpubBuilder.class.getClassLoader().getResourceAsStream(".properties"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws URISyntaxException, IOException, InterruptedException {
        ObjectMapper mapper = new ObjectMapper();
        List<Ang> angs = new ArrayList<>();
        int currentAng = 1;
        boolean next = true;
        do {
            Thread.sleep(WAIT);
            System.out.println("Reading Ang: " + currentAng);
            Ang ang = mapper.readValue(new URI(properties.getProperty("url") + currentAng).toURL(), Ang.class);
            angs.add(ang);
            if (ang.navigation().next() != null)
                currentAng = ang.navigation().next();
            else next = false;
        } while (next);
        System.out.println("Writing cache...");
        try (ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream(properties.getProperty("cache")))) {
            stream.writeObject(angs);
        }
        System.out.println("Written cache: " + properties.getProperty("cache"));
    }
}
