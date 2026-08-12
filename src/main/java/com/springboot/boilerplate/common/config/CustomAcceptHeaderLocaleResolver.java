package com.springboot.boilerplate.common.config;

import jakarta.servlet.http.HttpServletRequest;
import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

import java.util.Locale;

/**
 * Custom LocaleResolver that supports both standard locale formats and underscore-based formats.
 * Example supported formats:
 * - Standard: en-US
 * - Custom: en_US
 * This resolver overrides Spring's default AcceptHeaderLocaleResolver behavior
 * to handle clients that send locale values using an underscore separator.
 */
public class CustomAcceptHeaderLocaleResolver extends AcceptHeaderLocaleResolver {

    @NotNull
    @Override
    public Locale resolveLocale(HttpServletRequest request) {
        String acceptLanguage = request.getHeader("Accept-Language");

        if (StringUtils.hasText(acceptLanguage)) {
            // Handle custom locale format using underscore (e.g., en_US)
            if (acceptLanguage.contains("_")) {
                return parseUnderscoreLocale(acceptLanguage);
            }
        }

        // Use Spring default locale resolution for standard formats (e.g., en-US)
        return super.resolveLocale(request);
    }

    private Locale parseUnderscoreLocale(String acceptLanguage) {
        String[] parts = acceptLanguage.trim().split("_");

        if (parts.length >= 2) {
            String language = parts[0].toLowerCase();
            String country = parts[1].toUpperCase();
            return new Locale(language, country);
        } else if (parts.length == 1) {
            return new Locale(parts[0].toLowerCase());
        }

        // Return default locale if parsing fails
        return getDefaultLocale();
    }
}