package com.vvbs.researcher.client.interactions.dto;

public enum InteractionStatus {
    IN_PROGRESS("in_progress"), COMPLETE("complete");

    private final String text;

    InteractionStatus(String text) {
        this.text = text;
    }

    public String text() {
        return text;
    }
}
