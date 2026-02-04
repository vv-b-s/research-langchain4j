package com.vvbs.researcher.client.infographics;

import com.vvbs.researcher.client.infographics.dto.ImgenRequest;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class InfographicService {

    private static final String PROMPT_TEMPLATE = "A clean, professional infographic summary of: %s";

    @Inject
    @RestClient
    ImgenClient imgenClient;

    @ConfigProperty(name = "quarkus.rest-client.imgen-api.model")
    String imgenModel;

    public String generateImage(String description, int limit) {
        if (limit > 0) {
            description = description.substring(0, limit);
        }

        try {
            String prompt = PROMPT_TEMPLATE.formatted(description);
            var image = imgenClient.generate(imgenModel, ImgenRequest.of(prompt))
                    .getInlineImageData();

            return "data:%s;base64,%s".formatted(image.mimeType(), image.data());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
