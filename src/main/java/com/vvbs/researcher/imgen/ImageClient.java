package com.vvbs.researcher.imgen;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.annotation.RegisterClientHeaders;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/v1beta/models")
@RegisterRestClient(configKey = "imagen-api")
@RegisterClientHeaders(GeminiAuthFactory.class)
public interface ImageClient {

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("gemini-2.5-flash-image:generateContent")
    ImgenResponse generate(ImgenRequest request);

}
