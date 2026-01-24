package com.concurrency.learning.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.tags.Tag;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.*;
import java.util.stream.Collectors;

/**
 * OpenAPI configuration to control Swagger UI tag and operation ordering.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Java Concurrency Learning Platform")
                .version("1.0.0")
                .description("""
                    Interactive learning platform for Java concurrency concepts.
                    
                    **Learning Flow:**
                    1. Call `/concept` endpoint to learn the theory
                    2. Call `/exercise1`, `/exercise2`, etc. to practice
                    3. Implement the exercises in the source code
                    4. Run unit tests to validate your implementation
                    
                    **Source Code:** `src/main/java/com/concurrency/learning/concepts/`
                    """)
                .contact(new Contact()
                    .name("Concurrency Learning Platform"))
                .license(new License()
                    .name("MIT License")
                    .url("https://opensource.org/licenses/MIT")));
    }

    /**
     * Get operation sort prefix based on endpoint type.
     * Prefixes ensure correct ordering when Swagger UI sorts by operationId (alpha):
     * 1_concept -> 2_exercise1 -> 3_exercise2 -> 4_exercise3
     */
    private String getOperationSortPrefix(String path) {
        if (path.endsWith("/concept")) return "1_";
        if (path.endsWith("/exercise1")) return "2_";
        if (path.endsWith("/exercise2")) return "3_";
        if (path.endsWith("/exercise3")) return "4_";
        return "5_";
    }

    /**
     * Customizer that:
     * 1. Sorts tags alphabetically and removes duplicates (for correct section order)
     * 2. Prefixes operationIds so Swagger UI sorts operations correctly within each section
     */
    @Bean 
    public OpenApiCustomizer sortTagsAndOperations() {
        return openApi -> {
            // Sort tags alphabetically and remove duplicates
            if (openApi.getTags() != null) {
                List<Tag> sortedUniqueTags = openApi.getTags().stream()
                    .collect(Collectors.toMap(
                        Tag::getName,
                        tag -> tag,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new
                    ))
                    .values()
                    .stream()
                    .sorted(Comparator.comparing(Tag::getName))
                    .collect(Collectors.toList());
                
                openApi.setTags(sortedUniqueTags);
            }
            
            // Update operationIds with sortable prefixes
            if (openApi.getPaths() != null) {
                openApi.getPaths().forEach((path, pathItem) -> {
                    String prefix = getOperationSortPrefix(path);
                    
                    if (pathItem.getGet() != null) {
                        Operation op = pathItem.getGet();
                        String currentId = op.getOperationId();
                        if (currentId != null) {
                            op.setOperationId(prefix + currentId);
                        }
                    }
                });
            }
        };
    }
}
