package com.vvbs.researcher;

import com.vvbs.researcher.ai.AgenticWorkflow;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/research-assistant")
public class ResearchResource {

    @Inject
    AgenticWorkflow agenticWorkflow;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public ResearchResult runWorkflow(@QueryParam("topic") String topic) {
        return agenticWorkflow.conductResearch(topic);
    }
}
