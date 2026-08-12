package com.springboot.boilerplate.common.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.web.servlet.LocaleResolver;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Configuration
public class MessageConfig {

    /**
     * Configures the MessageSource for internationalization (i18n).
     *
     * Loads message resources from:
     * - messages.properties
     * - notification-messages.properties
     *
     * Supports locale-specific files:
     * - messages_en.properties
     * - messages_en_US.properties
     */
    @Bean
    public MessageSource messageSource() {
        ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();

        // Configure multiple message resource files
        messageSource.setBasenames("classpath:/messages", "classpath:/notification-messages");

        // Support UTF-8 characters for multilingual messages
        messageSource.setDefaultEncoding("UTF-8");
        return messageSource;
    }

    @Bean
    public LocaleResolver localeResolver() {
        CustomAcceptHeaderLocaleResolver resolver = new CustomAcceptHeaderLocaleResolver();
        resolver.setDefaultLocale(Locale.getDefault());
        List<Locale> supportedLocales = new ArrayList<>();

        // Add supported locales
        supportedLocales.add(new Locale("en", "US"));

        // Add language-only fallback locale
        supportedLocales.add(new Locale("en"));

        resolver.setSupportedLocales(supportedLocales);
        return resolver;
    }
}
