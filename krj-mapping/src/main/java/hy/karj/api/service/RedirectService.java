package hy.karj.api.service;

public interface RedirectService {

    /**
     * Retrieves the original URL associated with a shortened URL.
     * Looks up the shortened URL in the system and returns the corresponding
     * original URL along with additional metadata.
     *
     * @param shortCode the shortened URL identifier to look up
     * @return UrlDto containing the original URL and metadata
     */
    String retrieveOriginalUrl(String shortCode);
}
