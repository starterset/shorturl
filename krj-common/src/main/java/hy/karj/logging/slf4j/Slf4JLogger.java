package hy.karj.logging.slf4j;

import hy.karj.logging.AppLogger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Slf4JLogger implements AppLogger {

    private final Logger logger;

    public Slf4JLogger(Class<?> clazz) {
        this.logger = LoggerFactory.getLogger(clazz);
    }

    @Override
    public void info(String message, Object... args) {
        logger.info(message, args);
    }

    @Override
    public void debug(String message, Object... args) {
        logger.debug(message, args);
    }

    @Override
    public void warn(String message, Object... args) {
        logger.warn(message, args);
    }

    @Override
    public void error(String message, Throwable throwable, Object... args) {
        logger.error(message, throwable, args);
    }
}
