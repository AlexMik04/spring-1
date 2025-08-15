package com.spring.tasks.util.valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ValidObjects {
    private static final Logger logger = LoggerFactory.getLogger(ValidObjects.class);

    private ValidObjects() {}

    public static <T> boolean isWholeNumberType(T number) {
        if (number == null) {
            logger.warn("Provided number is null in isWholeNumberType");
            return false;
        }

        Class<?> clazz = number.getClass();
        return clazz == Byte.class
                || clazz == Short.class
                || clazz == Integer.class
                || clazz == Long.class;
    }
}
