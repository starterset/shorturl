package hy.karj.api.controller;

import hy.karj.api.dto.UrlDto;
import hy.karj.api.dto.UrlRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for handling URL shortening operations.
 * <p>
 * Provides endpoints for creating and deleting shortened URLs.
 * <p>
 * Base path: /
 *
 * @author Vahe
 * @version 1.0
 */
@RequestMapping("/")
public interface MappingController {

    /**
     * Creates a new shortened URL.
     *
     * @param urlRequestDto the request body containing the original URL to be shortened
     * @return ResponseEntity with HTTP status 201 (CREATED) and the shortened URL details
     */
    @PostMapping
    ResponseEntity<UrlDto> createShortUrl(@RequestBody UrlRequestDto urlRequestDto);

    /**
     * Deletes a shortened URL.
     *
     * @param shortCode the shortened URL identifier to be deleted
     * @return ResponseEntity with HTTP status 204 (NO CONTENT)
     */
    @DeleteMapping("/{shortCode}")
    ResponseEntity<Void> delete(@PathVariable String shortCode);
}
