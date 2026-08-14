package hy.karj.api.service.impl;

import hy.karj.api.dto.UrlDto;
import hy.karj.api.dto.UrlRequestDto;
import hy.karj.api.service.ShortenerService;
import hy.karj.logging.AppLogger;
import hy.karj.logging.provider.LoggerFactoryProvider;
import org.springframework.stereotype.Service;

@Service
public class ShortenerServiceImpl implements ShortenerService {

    private final AppLogger logger = LoggerFactoryProvider.getLoggerFactory().getLogger(UrlServiceImpl.class);

    @Override
    public UrlDto shortenUrl(UrlRequestDto url) {
        logger.info("Request for shortening URL: {}", url.url());
        // TODO implement
        return null;
    }

}
