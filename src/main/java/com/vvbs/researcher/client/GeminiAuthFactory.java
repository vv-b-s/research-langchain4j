package com.vvbs.researcher.client;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.MultivaluedHashMap;
import jakarta.ws.rs.core.MultivaluedMap;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.ext.ClientHeadersFactory;

@ApplicationScoped
public class GeminiAuthFactory implements ClientHeadersFactory {

    @ConfigProperty(name = "google-ai-key")
    String googleAiKey;

    @Override
    public MultivaluedMap<String, String> update(MultivaluedMap<String, String> incomingHeaders,
                                                 MultivaluedMap<String, String> clientHeaders) {
        var result = new MultivaluedHashMap<String, String>();
        result.add("x-goog-api-key", googleAiKey);
        return result;
    }
}
