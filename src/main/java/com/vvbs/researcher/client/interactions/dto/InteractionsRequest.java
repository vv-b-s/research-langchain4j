package com.vvbs.researcher.client.interactions.dto;

public record InteractionsRequest(String input, String agent, Boolean background) {
    public static InteractionsRequest forDeepResearch(String input, String agent) {
        return new InteractionsRequest(input, agent, true);
    }
}
