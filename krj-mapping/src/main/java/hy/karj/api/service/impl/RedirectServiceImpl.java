package hy.karj.api.service.impl;

import hy.karj.api.service.RedirectService;
import hy.karj.logging.AppLogger;
import hy.karj.logging.provider.LoggerFactoryProvider;
import org.springframework.stereotype.Service;

@Service
public class RedirectServiceImpl implements RedirectService {

    private final AppLogger logger = LoggerFactoryProvider.getLoggerFactory().getLogger(UrlServiceImpl.class);

    @Override
    public String retrieveOriginalUrl(String shortCode) {
        logger.info("Retrieving original URL for shortened URL: {}", shortCode);
        // TODO implement
        return "";
    }
}
