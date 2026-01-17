package com.example.urlshortener.service;

import com.example.urlshortener.domain.ClickEvent;
import com.example.urlshortener.domain.ShortUrl;
import com.example.urlshortener.repository.ClickEventRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AnalyticsService {

    private final ClickEventRepository clickEventRepository;

    public AnalyticsService(ClickEventRepository clickEventRepository) {
        this.clickEventRepository = clickEventRepository;
    }

    @Async
    public void trackClick(ShortUrl shortUrl, String ipAddress, String userAgent) {
        ClickEvent event = new ClickEvent();
        event.setShortUrl(shortUrl);
        event.setIpAddress(ipAddress);
        event.setUserAgent(userAgent);
        event.setClickedAt(LocalDateTime.now());
        clickEventRepository.save(event);
    }

    public List<ClickEvent> getClickHistory(Long shortUrlId) {
        return clickEventRepository.findByShortUrlId(shortUrlId);
    }
}
