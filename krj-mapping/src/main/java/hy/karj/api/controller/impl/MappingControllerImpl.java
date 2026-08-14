package hy.karj.api.controller.impl;

import hy.karj.api.controller.MappingController;
import hy.karj.api.dto.UrlDto;
import hy.karj.api.dto.UrlRequestDto;
import hy.karj.api.service.ShortenerService;
import hy.karj.api.service.UrlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MappingControllerImpl implements MappingController {

    ShortenerService shortenerService;
    UrlService urlService;

    /**
     * Constructs a UrlController with the specified UrlService.
     *
     * @param urlService the URL service to handle business logic
     */
    public MappingControllerImpl(UrlService urlService, ShortenerService shortenerService) {
        this.shortenerService = shortenerService;
        this.urlService = urlService;
    }

    @Override
    public ResponseEntity<UrlDto> createShortUrl(UrlRequestDto urlRequestDto) {
        UrlDto shortenedUrl = shortenerService.shortenUrl(urlRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(shortenedUrl);
    }

    @Override
    public ResponseEntity<Void> delete(String shortCode) {
        urlService.deleteUrl(shortCode);
        return ResponseEntity.noContent().build();
    }
}
