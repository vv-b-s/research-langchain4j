package com.vvbs.researcher.ai;

import com.vvbs.researcher.ResearchResult;
import dev.langchain4j.agentic.declarative.Output;
import dev.langchain4j.agentic.declarative.SequenceAgent;

//Due to lack of support on non-ai agents, this approach is not achievable right now.
//The AgenticProcessor, responsible for initialization of agents is preventing classes that are not interfaces
// https://github.com/quarkiverse/quarkus-langchain4j/blob/main/agentic/deployment/src/main/java/io/quarkiverse/langchain4j/agentic/deployment/AgenticProcessor.java#L487
//For now manual agentic workflow is the only way to run the sequence.

//public interface AgenticWorkflow {
//
//
//    @SequenceAgent(name = "Agentic workflow",
//            description = "Conducts all the research tasks and returns the concluded results",
//            subAgents = {PlanningAgent.class, ResearchAgent.class, SynthesisAgent.class, ImgenAgent.class})
//    ResearchResult conductResearch(String topic);
//
//    @Output
//    static ResearchResult constructResult(String plan, String findings, String report, String infographic) {
//        return new ResearchResult(plan, findings, report, infographic);
//    }
//}
