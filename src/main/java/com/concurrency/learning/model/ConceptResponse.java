package com.concurrency.learning.model;

import java.util.List;
import java.util.Map;

/**
 * Response model for concept explanations and examples.
 */
public record ConceptResponse(
    String conceptName,
    String description,
    List<String> keyPoints,
    String codeExample,
    String explanation,
    Map<String, Object> executionResult,
    List<String> commonPitfalls,
    List<String> bestPractices,
    String nextStep
) {}
