package utils;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;
import org.springframework.context.annotation.Import;

//@PropertySource("application.properties")
//@Component
//@Scope(SCOPE_CUCUMBER_GLUE)
@Configuration
@ComponentScan(basePackages = {"globalmanagers", "utils"})
@Import({PageObjectConfig.class})
public class SpringConfig {

}
