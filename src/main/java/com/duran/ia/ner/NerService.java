package com.duran.ia.ner;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class NerService {

    private static final Pattern PHONE = Pattern.compile("(\\+?\\d[\\d\\s\\-]{6,}\\d)");

    public String extractPhone(String text) {
        if (text == null) return null;
        Matcher m = PHONE.matcher(text);
        if (m.find()) {
            return m.group(1).replaceAll("\\s+", "");
        }
        return null;
    }

    public List<String> extractVictims(String text) {
        List<String> victims = new ArrayList<>();
        if (text == null) return victims;
        // heurística simple: busca palabras tipo "persona", "herido", nombres propios no trivial
        if (text.toLowerCase().contains("persona") || text.toLowerCase().contains("herido")) {
            victims.add("1 persona (mencionada en texto)");
        }
        return victims;
    }
}
