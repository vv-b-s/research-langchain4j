package com.vvbs.researcher.imgen;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class InfographicService {

    private static final String PROMPT_TEMPLATE = "A clean, professional infographic summary of: %s";

    @Inject
    @RestClient
    ImageClient imageClient;

    public String generateImage(String description, int limit) {
        if (limit > 0) {
            description = description.substring(0, limit);
        }

        try {
            String prompt = PROMPT_TEMPLATE.formatted(description);
            var image = imageClient.generate(ImgenRequest.of(prompt))
                    .getInlineImageData();

            return "data:%s;base64,%s".formatted(image.mimeType(), image.data());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
