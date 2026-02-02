package com.vvbs.researcher.ai;

import dev.langchain4j.agent.tool.Tool;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ResearchTools {
    @Tool("Search Google for information")
    public String search(String query) {
        // In a real app, call a search API (Google Custom Search, Tavily, etc.)
        // For now, we return mock data to make the code runnable immediately.
        return "[SEARCH RESULT]: details about " + query + " (Simulated findings: Major breakthrough in 2026)";
    }
}
