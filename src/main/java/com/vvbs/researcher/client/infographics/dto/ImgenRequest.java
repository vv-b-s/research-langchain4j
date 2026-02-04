package com.vvbs.researcher.client.infographics.dto;

import java.util.List;

public record ImgenRequest(List<Content> contents) {

    public static ImgenRequest of(String context) {
        var parts = List.of(new Part(context));
        var content = new Content(parts);
        return new ImgenRequest(List.of(content));
    }

    public record Content(List<Part> parts) {}
    public record Part(String text) {
    }
}
