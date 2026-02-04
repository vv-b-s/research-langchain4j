package com.vvbs.researcher.client.infographics;

import com.vvbs.researcher.client.infographics.dto.ImgenRequest;
import com.vvbs.researcher.client.GeminiAuthFactory;
import com.vvbs.researcher.client.infographics.dto.ImgenResponse;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.annotation.RegisterClientHeaders;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/v1beta")
@RegisterRestClient(configKey = "imgen-api")
@RegisterClientHeaders(GeminiAuthFactory.class)
public interface ImgenClient {

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("models/{model}:generateContent")
    ImgenResponse generate(@PathParam("model") String model, ImgenRequest request);


}
