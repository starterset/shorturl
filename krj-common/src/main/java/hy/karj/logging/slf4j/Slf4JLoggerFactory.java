package hy.karj.logging.slf4j;

import hy.karj.logging.AppLogger;
import hy.karj.logging.AppLoggerFactory;

public class Slf4JLoggerFactory implements AppLoggerFactory {
    @Override
    public AppLogger getLogger(Class<?> clazz) {
        return new Slf4JLogger(clazz);
    }
}
