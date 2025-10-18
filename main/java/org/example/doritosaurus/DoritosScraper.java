package org.example.doritosaurus;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class DoritosScraper {
    public List<String> scrape(String name) {
        List<String> flavors = new ArrayList<>();
        String url = String.format("https://www.taquitos.net/chips/%s", name);

        try {
            Document doc = Jsoup.connect(url).get();
            Elements listItems = doc.select("div#reviewtop ul li:has(a[href~=/snacks\\.php\\?category_code=\\d+])");
            for (Element li : listItems) {
                flavors.add(li.text().replaceAll("\\s*\\(\\d+\\s+snacks\\)$", ""));
            }
        } catch (IOException e) {
            flavors.add("error");
        }
        return flavors;
    }
}
