package com.vvbs.researcher.ai;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import jakarta.enterprise.context.Dependent;


@Dependent
public interface SynthesisAgent {
    @Agent(name = "Synthesizer",
            description = "Synthesizes research results",
            outputKey = AgentOutputKey.SYNTHESIS)
    @SystemMessage("""
            You are a Report Synthesizer.
            Create a concise executive report based strictly on the research notes.
            """)
    String synthesizeReport(@UserMessage String findings);
}
