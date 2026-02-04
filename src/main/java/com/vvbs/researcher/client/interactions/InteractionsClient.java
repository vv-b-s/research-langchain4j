package com.vvbs.researcher.client.interactions;

import com.vvbs.researcher.client.GeminiAuthFactory;
import com.vvbs.researcher.client.interactions.dto.InteractionsRequest;
import com.vvbs.researcher.client.interactions.dto.InteractionsResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.annotation.RegisterClientHeaders;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/v1beta/interactions")
@RegisterClientHeaders(GeminiAuthFactory.class)
@RegisterRestClient(configKey = "interactions-api")
public interface InteractionsClient {

    @POST
    InteractionsResponse sendRequest(InteractionsRequest request);

    @GET
    @Path("{interactionId}")
    InteractionsResponse pollInteractionResult(@PathParam("interactionId") String interactionId);
}
