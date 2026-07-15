package com.gocorporate;

import java.util.Locale;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

@Configuration
public class ProjectConfig implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {

        // La página principal y el formulario de autenticación
        // están dentro de templates/index.html
        registry.addViewController("/")
                .setViewName("index");
    }

    @Bean
    public LocaleResolver localeResolver() {

        SessionLocaleResolver resolver =
                new SessionLocaleResolver();

        resolver.setDefaultLocale(Locale.getDefault());
        resolver.setLocaleAttributeName(
                "session.current.locale"
        );

        resolver.setTimeZoneAttributeName(
                "session.current.timezone"
        );

        return resolver;
    }

    @Bean
    public LocaleChangeInterceptor localeChangeInterceptor() {

        LocaleChangeInterceptor interceptor =
                new LocaleChangeInterceptor();

        interceptor.setParamName("lang");

        return interceptor;
    }

    @Override
    public void addInterceptors(
            InterceptorRegistry registry
    ) {

        registry.addInterceptor(
                localeChangeInterceptor()
        );
    }

    @Bean
    public MessageSource messageSource() {

        ResourceBundleMessageSource messageSource =
                new ResourceBundleMessageSource();

        messageSource.setBasenames("messages");
        messageSource.setDefaultEncoding("UTF-8");

        return messageSource;
    }
}