package com.vvbs.researcher.ai;

import com.vvbs.researcher.client.interactions.InteractionsService;
import com.vvbs.researcher.client.interactions.dto.InteractionsRequest;
import dev.langchain4j.agentic.Agent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@ApplicationScoped
public class ResearchAgent {

    @Inject
    InteractionsService interactionsService;

    @ConfigProperty(name = "quarkus.rest-client.interactions-api.model")
    String interactionsModel;

    @Agent(name = "Researcher",
            description = "Conducts a research based on the given plan",
            outputKey = AgentOutputKey.RESEARCH)
    public String conductResearch(String plan) {
        return interactionsService.performInteraction(InteractionsRequest.forDeepResearch(plan, interactionsModel))
                .await()
                .indefinitely()
                .outputs().getFirst().text();
    }

}
