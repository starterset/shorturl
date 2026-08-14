package hy.karj.logging.provider;

import hy.karj.logging.AppLoggerFactory;
import hy.karj.logging.slf4j.Slf4JLoggerFactory;

public class LoggerFactoryProvider {

    private static AppLoggerFactory loggerFactory = new Slf4JLoggerFactory();

    public static AppLoggerFactory getLoggerFactory() {
        return loggerFactory;
    }

    public static void setLoggerFactory(AppLoggerFactory factory) {
        loggerFactory = factory;
    }

    private LoggerFactoryProvider() {
        /* This utility class should not be instantiated */
    }
}
