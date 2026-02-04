package com.vvbs.researcher.ai;

import com.vvbs.researcher.ResearchResult;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@Dependent
public class ManualAgenticWorkflow {

    @Inject
    PlanningAgent planningAgent;

    @Inject
    SynthesisAgent synthesisAgent;

    @Inject
    ResearchAgent researchAgent;

    @Inject
    ImgenAgent imgenAgent;

    public ResearchResult conductResearch(String topic) {
        String plan = planningAgent.createPlan(topic);
        String findings = researchAgent.conductResearch(plan);
        String report = synthesisAgent.synthesizeReport(findings);
        String infographic = imgenAgent.generateImage(report);

        return new ResearchResult(plan, findings, report, infographic);
    }
}
