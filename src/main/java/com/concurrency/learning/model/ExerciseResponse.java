package com.concurrency.learning.model;

import java.util.List;
import java.util.Map;

/**
 * Response model for exercise results.
 */
public record ExerciseResponse(
    String exerciseName,
    String description,
    String difficulty,
    List<String> hints,
    String codeTemplate,
    Map<String, Object> result,
    boolean success,
    String feedback,
    List<String> conceptsUsed
) {}
