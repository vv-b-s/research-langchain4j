package com.vvbs.researcher.client.interactions.dto;

import java.util.List;

public record InteractionsResponse(String id, String status, List<Output> outputs) {

    public record Output(String type, String text) {
    }
}
