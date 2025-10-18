package org.example.doritosaurus;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Controller {
    private final DoritosScraper scraper;

    public Controller(DoritosScraper scraper) {
        this.scraper = scraper;
    }

    @GetMapping("/flavors/{name}")
    public List<String> flavors(@PathVariable String name) {
        return scraper.scrape(name);
    }
}