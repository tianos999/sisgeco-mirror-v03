package config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableWebMvc
public class WebConfig implements WebMvcConfigurer {
	
	/**
	 * Configures resource handlers for serving static resources.
	 * This method maps URL patterns to specific locations in the classpath or file system.
	 *
	 * @param registry the registry to which resource handlers are added
	 */
	@Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/resources/**") // URL pattern to match static resources
                .addResourceLocations("/static/", "/public/"); // Locations where resources are found
    }
	
}
