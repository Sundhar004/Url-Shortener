package com.example.urlshortener.service;

import com.example.urlshortener.domain.ShortUrl;
import com.example.urlshortener.exception.ShortUrlNotFoundException;
import com.example.urlshortener.repository.ShortUrlRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UrlShorteningService {

    private final ShortUrlRepository repository;
    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int BASE = ALPHABET.length();

    public UrlShorteningService(ShortUrlRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public ShortUrl shortenUrl(String originalUrl) {
        // Save first to generate ID
        ShortUrl shortUrl = new ShortUrl();
        shortUrl.setOriginalUrl(originalUrl);
        shortUrl = repository.save(shortUrl);

        // Encode ID to Base62
        String shortCode = encode(shortUrl.getId());
        shortUrl.setShortCode(shortCode);

        return repository.save(shortUrl);
    }

    public ShortUrl getOriginalUrl(String shortCode) {
        return repository.findByShortCode(shortCode)
                .orElseThrow(() -> new ShortUrlNotFoundException("URL not found"));
    }

    private String encode(long num) {
        StringBuilder sb = new StringBuilder();
        if (num == 0) {
            return String.valueOf(ALPHABET.charAt(0));
        }
        while (num > 0) {
            sb.append(ALPHABET.charAt((int) (num % BASE)));
            num /= BASE;
        }
        return sb.reverse().toString();
    }
}
