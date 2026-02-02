package com.vvbs.researcher.ai;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import io.quarkiverse.langchain4j.ToolBox;

public class Agents {

    @RegisterAiService(modelName = "planning-model")
    public interface PlanningAgent {

        @SystemMessage("""
                "You are a Research Planner.
                 Create a numbered research plan with 3 specific tasks.
                 """)
        String createPlan(@UserMessage String topic);

    }

    @RegisterAiService(modelName = "research-model")
    public interface ResearchAgent {

        @ToolBox(ResearchTools.class)
        @SystemMessage("""
                You are a Research Agent.
                For each task in the provided plan, execute **exactly one** search query.
                Do not search the same topic twice.
                After searching, immediately compile the findings and stop.
                Do not ask for clarification.
                Use only the provided tools for search results.
        """)
        String conductResearch(@UserMessage String plan);
    }

    @RegisterAiService(modelName = "synthesis-model")
    public interface SynthesisAgent {
        @SystemMessage("""
        You are a Report Synthesizer.
        Create a concise executive report based strictly on the research notes.
        """)
        String synthesizeReport(@UserMessage String notes);
    }

}
