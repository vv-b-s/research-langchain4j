package com.vvbs.researcher.ai;

import com.vvbs.researcher.ResearchResult;
import dev.langchain4j.agentic.declarative.Output;
import dev.langchain4j.agentic.declarative.SequenceAgent;

public interface AgenticWorkflow {


    @SequenceAgent(name = "Agentic workflow",
            description = "Conducts all the research tasks and returns the concluded results",
            subAgents = {PlanningAgent.class, ResearchAgent.class, SynthesisAgent.class, ImgenAgent.class})
    ResearchResult conductResearch(String topic);

    @Output
    static ResearchResult constructResult(String plan, String findings, String report, String infographic) {
        return new ResearchResult(plan, findings, report, infographic);
    }
}
