package org.example.enums;

import org.example.ConsecutiveCharRemover;

/**
 * Character processing strategy enum
 */
public enum RemovalStrategy {
    // Simple removal strategy: directly remove consecutive repeated characters
    SIMPLE_REMOVAL((matcher, originalStr) -> ""),

    // Replacement strategy: replace consecutive repeated characters with the previous character (if it exists)
    REPLACE_WITH_PREVIOUS((matcher, originalStr) -> {
        int start = matcher.start();
        // Get the character before the match (if exist)
        if (start > 0) {
            // Use the character before the matching position in the original string
            return String.valueOf(originalStr.charAt(start - 1));
        }
        return "";
    });

    //Replace function interface
    private final ConsecutiveCharRemover.ReplacementFunction replacementFunction;

    /**
     * Constructor
     * @param replacementFunction replacement function
     */
    RemovalStrategy(ConsecutiveCharRemover.ReplacementFunction replacementFunction) {
        this.replacementFunction = replacementFunction;
    }

    /**
     * Get the replacement function
     * @return replacement function
     */
    public ConsecutiveCharRemover.ReplacementFunction getReplacementFunction() {
        return replacementFunction;
    }
}