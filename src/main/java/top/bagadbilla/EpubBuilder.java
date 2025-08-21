package top.bagadbilla;

import io.documentnode.epub4j.domain.*;
import io.documentnode.epub4j.epub.EpubWriter;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import top.bagadbilla.model.Ang;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class EpubBuilder {
    private static final Properties properties = new Properties();
    private static final Map<Character, Character> NUMERAL_MAP = Map.of(
            '0', '੦',
            '1', '੧',
            '2', '੨',
            '3', '੩',
            '4', '੪',
            '5', '੫',
            '6', '੬',
            '7', '੭',
            '8', '੮',
            '9', '੯'
    );

    static {
        try {
            properties.load(EpubBuilder.class.getClassLoader().getResourceAsStream(".properties"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @SuppressWarnings({"unchecked", "DataFlowIssue"})
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        List<Ang> angs;
        System.out.println("Reading cache...");
        try (ObjectInputStream stream = new ObjectInputStream(new FileInputStream(properties.getProperty("cache")))) {
            angs = (ArrayList<Ang>) stream.readObject();
        }
        System.out.println("Compiling ebook...");
        Book book = new Book();
        Metadata metadata = book.getMetadata();
        metadata.addTitle("ਸ੍ਰੀ ਗੁਰੂ ਗ੍ਰੰਥ ਸਾਹਿਬ");
        metadata.addAuthor(new Author("ਗੁਰਬਾਣੀ"));
        book.setCoverImage(new Resource(EpubBuilder.class.getClassLoader().getResourceAsStream("ggs.jpg"), "cover.jpg"));
        book.addResource(new Resource(EpubBuilder.class.getClassLoader().getResourceAsStream("style.css"), "style.css"));
        TOCReference toc = book.addSection("ਸ੍ਰੀ ਗੁਰੂ ਗ੍ਰੰਥ ਸਾਹਿਬ",
                new Resource(EpubBuilder.class.getClassLoader().getResourceAsStream("title.html"), "title.html")
        );
        Document doc = Jsoup.parse(EpubBuilder.class.getClassLoader().getResourceAsStream("ang.html"), "UTF-8", "");
        for (Ang ang : angs) {
            Document dang = doc.clone();
            String title = String.format("ਅੰਗ %s - Page %d", toPunjabiNumeral(ang.source().pageNo()), ang.source().pageNo());
            dang.title(title);
            dang.body().select("h2.ang-title").html("ਅੰਗ " + toPunjabiNumeral(ang.source().pageNo()));
            dang.body().select("h3.ang-title-en").html("Page " + ang.source().pageNo());
            Element content = dang.body().select("div.content").first();
            content.empty();
            for (Ang.Page page : ang.page()) {
                Element verseDiv = dang.createElement("div").addClass("verse");
                verseDiv.appendChild(dang.createElement("p").addClass("line").html(page.verse().unicode()));
                String putr = page.translation().pu().bdb().unicode();
                if (putr != null && !putr.isEmpty())
                    verseDiv.appendChild(dang.createElement("p").addClass("translation").addClass("pu").html(putr));
                String entr = page.translation().en().bdb();
                if (entr != null && !entr.isEmpty())
                    verseDiv.appendChild(dang.createElement("p").addClass("translation").addClass("en").html(entr));
                int writer = page.writer().writerId();
                String puraag = page.raag().unicode() + (writer > 0 && writer <= 9 ? ", ਮਹਲਾ " + toPunjabiNumeral(writer) : writer == 10 ? ", ਪਾਤਿਸਾਹੀ ੧੦" : "");
                String enraag = page.raag().english() + (writer > 0 && writer <= 9 ? ", Mehla " + writer : writer == 10 ? ", Patshahi 10" : "");
                verseDiv.appendChild(dang.createElement("p").addClass("raag").addClass("pu").html(puraag));
                verseDiv.appendChild(dang.createElement("p").addClass("raag").addClass("en").html(enraag));
                content.appendChild(verseDiv);
            }
            book.addSection(toc, title, new Resource(dang.outerHtml().getBytes(StandardCharsets.UTF_8), String.format("%04d.html", ang.source().pageNo())));
        }
        System.out.println("Writing ebook...");
        EpubWriter writer = new EpubWriter();
        writer.write(book, new FileOutputStream(properties.getProperty("epub")));
        System.out.println("Written ebook: " + properties.getProperty("epub"));
    }

    private static String toPunjabiNumeral(int num) {
        String snum = String.valueOf(num);
        StringBuilder sb = new StringBuilder();
        for (char c : snum.toCharArray()) {
            sb.append(NUMERAL_MAP.get(c));
        }
        return sb.toString();
    }
}
