package com.vvbs.researcher.ai;

import com.vvbs.researcher.ResearchResult;
import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.model.chat.ChatModel;
import io.quarkiverse.langchain4j.deployment.items.SelectedChatModelProviderBuildItem;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ManualAgenticWorkflow {

    private ChatModel chatModel;

    @PostConstruct
    void init() {
        chatModel =
    }

    public ResearchResult conductResearch(String topic) {

    }

    private <T> T buildAiAgent(Class<T> agentType) {

        return AgenticServices
    }

}
