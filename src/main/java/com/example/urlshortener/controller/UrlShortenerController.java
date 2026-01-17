package com.example.urlshortener.controller;

import com.example.urlshortener.domain.ClickEvent;
import com.example.urlshortener.domain.ShortUrl;
import com.example.urlshortener.dto.ShortenRequest;
import com.example.urlshortener.dto.ShortenResponse;
import com.example.urlshortener.service.AnalyticsService;
import com.example.urlshortener.service.UrlShorteningService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.util.List;

@RestController
public class UrlShortenerController {

    private final UrlShorteningService urlShorteningService;
    private final AnalyticsService analyticsService;

    public UrlShortenerController(UrlShorteningService urlShorteningService, AnalyticsService analyticsService) {
        this.urlShorteningService = urlShorteningService;
        this.analyticsService = analyticsService;
    }

    @PostMapping("/api/v1/shorten")
    public ResponseEntity<ShortenResponse> shortenUrl(@RequestBody ShortenRequest request) {
        ShortUrl shortUrl = urlShorteningService.shortenUrl(request.getOriginalUrl());
        String uri = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/{code}")
                .buildAndExpand(shortUrl.getShortCode())
                .toUriString();

        return ResponseEntity.ok(new ShortenResponse(shortUrl.getShortCode(), uri));
    }

    @GetMapping("/{shortCode:[a-zA-Z0-9]+}")
    public void redirect(@PathVariable String shortCode, HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        ShortUrl shortUrl = urlShorteningService.getOriginalUrl(shortCode);

        // Track the click asynchronously (fire and forget logic in service)
        analyticsService.trackClick(shortUrl, request.getRemoteAddr(), request.getHeader(HttpHeaders.USER_AGENT));

        response.sendRedirect(shortUrl.getOriginalUrl());
    }

    @GetMapping("/api/v1/stats/{shortCode}")
    public ResponseEntity<List<ClickEvent>> getStats(@PathVariable String shortCode) {
        ShortUrl shortUrl = urlShorteningService.getOriginalUrl(shortCode);
        return ResponseEntity.ok(analyticsService.getClickHistory(shortUrl.getId()));
    }
}
