package hy.karj.api.service;

/**
 * Service interface for URL management operations.
 * <p>
 * Defines the contract for URL shortening, retrieval, update, deletion, and statistics
 * retrieval operations. Implementations of this interface provide the business logic
 * for managing shortened URLs and their associated data.
 * 
 * @author Vahe
 * @version 1.0
 */
public interface UrlService {

    /**
     * Deletes a shortened URL and its associated data.
     * Removes the shortened URL mapping from the system, making it
     * inaccessible for future retrievals.
     * 
     * @param shortCode the shortened URL identifier to delete
     */
    void deleteUrl(String shortCode);
}
