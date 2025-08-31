package org.example;
import org.example.enums.RemovalStrategy;

import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Continuous Character Processor Class
 * Uses the strategy pattern to handle consecutive repeated characters in a string
 */
public class ConsecutiveCharRemover {

    // Regular expression pattern to match 3 or more consecutive identical characters
    private static final Pattern CONSECUTIVE_CHARS_PATTERN = Pattern.compile("(.)\\1{2,}");

    // Replacement strategy function
    private final Function<String, String> replacementStrategy;

    /**
     * Replace function interface
     */
    @FunctionalInterface
    public interface ReplacementFunction {
        String apply(Matcher matcher, String originalString);
    }

    /**
     * Constructor
     * @param strategy Treatment strategy
     */
    public ConsecutiveCharRemover(RemovalStrategy strategy) {
        this.replacementStrategy = input -> {

            //print input string
            System.out.println("-> "+input);

            // Create a matcher
            Matcher matcher = CONSECUTIVE_CHARS_PATTERN.matcher(input);
            // Build the result using StringBuffer
            StringBuffer result = new StringBuffer();

            // Find all consecutive matches of characters
            while (matcher.find()) {
                // Apply the replacement strategy and append to the result
                String replacement = strategy.getReplacementFunction().apply(matcher, input);
                matcher.appendReplacement(result, Matcher.quoteReplacement(replacement));
            }
            // Append to results
            matcher.appendTail(result);

            return result.toString();
        };
    }

    /**
     * Process the input string, removing or replacing consecutive repeated characters
     * @param input input string
     * @return processed string
     */
    public String process(String input) {
        String current = input;
        String previous;

        // Loop until the string no longer changes
        do {
            previous = current;
            current = replacementStrategy.apply(previous);
        } while (!current.equals(previous));

        return current;
    }


}