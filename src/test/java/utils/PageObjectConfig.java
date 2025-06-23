package utils;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;
import org.springframework.context.annotation.Import;

@Configuration
@ComponentScan(basePackages = "pageobjects",
        excludeFilters = @ComponentScan.Filter(type = FilterType.CUSTOM,
                classes = PageObjectExclusionFilter.class))
public class PageObjectConfig {
}
