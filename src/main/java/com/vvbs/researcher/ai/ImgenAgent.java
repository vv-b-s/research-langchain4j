package com.vvbs.researcher.ai;

import com.vvbs.researcher.client.infographics.InfographicService;
import dev.langchain4j.agentic.Agent;
import jakarta.inject.Inject;

public class ImgenAgent {
    private static final int CONTEXT_LIMIT = 400;

    @Inject
    InfographicService infographicService;

    @Agent(name = "Infographic image generator",
            description = "Generates infographic images, based on the given context",
            outputKey = AgentOutputKey.INFOGRAPHIC)
    public String generateImage(String report) {
        return infographicService.generateImage(report, CONTEXT_LIMIT);
    }
}
