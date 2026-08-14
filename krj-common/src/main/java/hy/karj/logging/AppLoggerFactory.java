package hy.karj.logging;

public interface AppLoggerFactory {
    AppLogger getLogger(Class<?> clazz);
}
