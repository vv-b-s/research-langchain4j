package com.vvbs.researcher.imgen;

import java.util.List;
import java.util.stream.Stream;

public record ImgenResponse(List<Candidate> candidates) {

    public InlineData getInlineImageData() {
        return candidates.stream()
                .findFirst()
                .map(Candidate::content)
                .map(Content::parts)
                .stream().flatMap(List::stream)
                .filter(part -> part.inlineData != null)
                .findFirst()
                .map(Part::inlineData)
                .orElse(null);
    }

    public record Candidate(Content content) {}

    public record Content(List<Part> parts) {}
    public record Part(InlineData inlineData) {}

    public record InlineData(String mimeType, String data) {}
}
