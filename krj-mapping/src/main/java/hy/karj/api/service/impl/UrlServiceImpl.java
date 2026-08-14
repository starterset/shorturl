package hy.karj.api.service.impl;

import hy.karj.api.service.UrlService;
import hy.karj.logging.AppLogger;
import hy.karj.logging.provider.LoggerFactoryProvider;
import org.springframework.stereotype.Service;

@Service
public class UrlServiceImpl implements UrlService {

    private final AppLogger logger = LoggerFactoryProvider.getLoggerFactory().getLogger(UrlServiceImpl.class);

    @Override
    public void deleteUrl(String shortCode) {
        logger.info("Deleting URL: {}", shortCode);
        // TODO implement
    }
}
