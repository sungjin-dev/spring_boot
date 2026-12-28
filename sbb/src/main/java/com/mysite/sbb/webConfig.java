package com.mysite.sbb;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
public class webConfig {
    @Bean
    public InternalResourceViewResolver viewResolver() {
        InternalResourceViewResolver resolver = new InternalResourceViewResolver("/WEB-INF/views/", ".jsp");
        resolver.setExposedContextBeanNames("commonUtil");
        return resolver;
    }
}


// # JSP View Resolver
// spring.mvc.view.prefix=/WEB-INF/views/
// spring.mvc.view.suffix=.jsp 