package com.vvbs.researcher.client.interactions;

import com.vvbs.researcher.client.interactions.dto.InteractionsRequest;
import com.vvbs.researcher.client.interactions.dto.InteractionsResponse;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.time.Duration;
import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

import static com.vvbs.researcher.client.interactions.dto.InteractionStatus.IN_PROGRESS;

@ApplicationScoped
public class InteractionsService {

    private AtomicReference<ZonedDateTime> lastTriggered = new AtomicReference<>();
    private Set<String> interactionPoll = Collections.synchronizedSet(new HashSet<>());

    @Inject
    @RestClient
    InteractionsClient interactionsClient;
    @ConfigProperty(name = "quarkus.rest-client.interactions-api.per-min-limit")
    Integer maxInteractionsPerMinute;

    public Uni<InteractionsResponse> performInteraction(InteractionsRequest request) {
        return Uni.createFrom().item(request)
                .onItem().transform(this::generateInteractionResponse);
    }

    private InteractionsResponse generateInteractionResponse(InteractionsRequest interactionsRequest) {
        while (interactionPoll.size() >= maxInteractionsPerMinute) {
            if (shouldResetQueue()) {
                interactionPoll.clear();
                lastTriggered.set(null);
            }
        }

        if (lastTriggered.get() == null) {
            lastTriggered.set(ZonedDateTime.now());
        }

        String interactionId = interactionsClient.sendRequest(interactionsRequest).id();
        interactionPoll.add(interactionId);
        InteractionsResponse interactionsResponse;
        try {
            while ((interactionsResponse = interactionsClient.pollInteractionResult(interactionId))
                    .status().equals(IN_PROGRESS.text())) {
                System.out.println("Waiting for deep research to complete");
                Thread.sleep(30_000);
            }
        } catch (InterruptedException ie) {
            ie.printStackTrace();
            return null;
        }

        return interactionsResponse;
    }

    private boolean shouldResetQueue() {
        return lastTriggered.get() == null ||
                Duration.between(lastTriggered.get(), ZonedDateTime.now()).toMinutes() > 1;
    }
}
