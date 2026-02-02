package com.vvbs.researcher;

import com.vvbs.researcher.ai.Agents;
import com.vvbs.researcher.imgen.InfographicService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/research-assistant")
public class ResearchResource {

    @Inject
    Agents.PlanningAgent planningAgent;

    @Inject
    Agents.ResearchAgent researchAgent;

    @Inject
    Agents.SynthesisAgent synthesisAgent;

    @Inject
    InfographicService infographicService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public ResearchResult runWorkflow(@QueryParam("topic") String topic) {
        System.out.println("Creating plan...");
        String plan = planningAgent.createPlan(topic);
        System.out.printf("Plan created:%n%s%n", plan);

        System.out.println("Researching...");
        String findings = researchAgent.conductResearch(plan);
        System.out.printf("Research complete:%n%s%n", findings);

        System.out.println("Generating report...");
        String report = synthesisAgent.synthesizeReport(findings);
        System.out.printf("Report generated:%n%s%n", report);

        System.out.println("Generating image...");
        String image = infographicService.generateImage(report, 400);

        return new ResearchResult(plan, findings, report, image);
    }
}
