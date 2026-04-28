/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package SystemDesign.URLShortener;

/*
 * Topic: Design a URL Shortener.
 * Problem: Convert long URLs into small unique codes and resolve them back to the original URL.
 * Core Entities: UrlShortenerService, code generator, and lookup maps.
 * Important 1: Keep the code generation separate from URL lookup so the design can evolve without changing the API flow.
 * Important 2: In interviews, discuss uniqueness, expiration, analytics, collision handling, and distributed ID generation.
 * Interview Focus: This problem is a standard backend design question because it combines mapping, encoding, and API behavior.
 */
import java.util.HashMap;
import java.util.Map;

public class URLShortenerDemo {
    public static void main(String[] args) {
        UrlShortenerService shortenerService = new UrlShortenerService();
        String shortCode = shortenerService.shorten("https://example.com/system-design/parking-lot");

        System.out.println("Short code: " + shortCode);
        System.out.println("Resolved URL: " + shortenerService.resolve(shortCode));
    }
}

class UrlShortenerService {
    private static final String BASE62 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private final Map<String, String> codeToUrl = new HashMap<>();
    private final Map<String, String> urlToCode = new HashMap<>();
    private long sequence = 1;

    public String shorten(String longUrl) {
        if (urlToCode.containsKey(longUrl)) {
            return urlToCode.get(longUrl);
        }

        String shortCode = encode(sequence++);
        codeToUrl.put(shortCode, longUrl);
        urlToCode.put(longUrl, shortCode);
        return shortCode;
    }

    public String resolve(String shortCode) {
        return codeToUrl.get(shortCode);
    }

    private String encode(long number) {
        StringBuilder builder = new StringBuilder();
        long current = number;

        while (current > 0) {
            builder.append(BASE62.charAt((int) (current % 62)));
            current /= 62;
        }
        return builder.reverse().toString();
    }
}
