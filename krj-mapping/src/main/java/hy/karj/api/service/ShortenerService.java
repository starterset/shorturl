package hy.karj.api.service;

import hy.karj.api.dto.UrlDto;
import hy.karj.api.dto.UrlRequestDto;

/**
 * Service interface for URL shortening operations.
 * <p>
 * Defines the contract for URL shortening and retrieval functionality.
 * Implementations of this interface handle the core logic for converting
 * long URLs into shortened versions and managing shortened URL data.
 * 
 * @author Vahe
 * @version 1.0
 */
public interface ShortenerService {

    /**
     * Creates a shortened URL from the provided URL request.
     * Converts a long URL into a shortened version and stores the mapping
     * for future retrieval.
     *
     * @param urlRequestDto the request containing the original URL to be shortened
     * @return UrlDto containing the shortened URL details and the original URL
     */
    UrlDto shortenUrl(UrlRequestDto urlRequestDto);
}
