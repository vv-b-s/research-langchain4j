package com.vvbs.researcher.ai;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import jakarta.enterprise.context.Dependent;

@Dependent
public interface PlanningAgent {
    @Agent(name = "Research Planner",
            description = "Creates a numbered research plan with 3 specific tasks.",
            outputKey = AgentOutputKey.PLAN)
    @SystemMessage("""
            "You are a Research Planner.
             Create a numbered research plan with 3 specific tasks.
             """)
    String createPlan(@UserMessage String topic);
}
