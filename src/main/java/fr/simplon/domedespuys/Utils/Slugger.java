package fr.simplon.domedespuys.Utils;

import com.github.slugify.Slugify;
import org.springframework.stereotype.Component;

@Component
public class Slugger {

    private final Slugify slugify = Slugify.builder().build();

    public String slugify(String text) {
        return slugify.slugify(text);
    }
}