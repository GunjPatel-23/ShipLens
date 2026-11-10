package com.shiplens.parser;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Validates and identifies text patterns using regular expressions.
 */
public class PatternValidator {

    public boolean matches(String text, String regex) {

        if (text == null || regex == null) {
            return false;
        }

        return Pattern.matches(regex, text);
    }

    public List<String> findMatches(String text, String regex) {

        List<String> results = new ArrayList<>();

        if (text == null || regex == null) {
            return results;
        }

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            results.add(matcher.group());
        }

        return results;
    }
}
