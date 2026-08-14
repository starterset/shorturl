package hy.karj.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.view.RedirectView;

/**
 * REST controller for handling URL redirection.
 * <p>
 * Provides an endpoint for redirecting to the original URL based on a shortened URL.
 * </p>
 * Base path: /
 *
 * @author Vahe
 * @version 1.0
 */
@RequestMapping("/")
public interface RedirectController {

    /**
     * Retrieves the original URL associated with a shortened URL.
     *
     * @param shortCode the shortened URL identifier
     * @return ResponseEntity with HTTP status 200 (OK) and the URL details
     */
    @GetMapping("/{shortCode}")
    RedirectView redirectToOriginalUrl(@PathVariable String shortCode);
}
