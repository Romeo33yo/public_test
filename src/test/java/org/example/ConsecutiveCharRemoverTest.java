package org.example;

import org.example.enums.RemovalStrategy;
import org.junit.Test;


public class ConsecutiveCharRemoverTest {

    /**
     * Test simple removal strategy
     */

    @Test
    public void testSimpleRemoval() {
        System.out.println("=== Testing Simple Removal Strategy ===");
        ConsecutiveCharRemover remover = new ConsecutiveCharRemover(RemovalStrategy.SIMPLE_REMOVAL);

        // Test Case 1
        String input1 = "aabcccbbad";
        String result1 = remover.process(input1);
        System.out.println("Input: " + input1 + ", Output: " + result1);
        assert result1.equals("d") : "Test failed for simple removal - input: " + input1;

        // Test Case 2
        String input2 = "abcccbad";
        String result2 = remover.process(input2);
        System.out.println("Input: " + input2 + ", Output: " + result2);
        assert result2.equals("abbad") : "Test failed for simple removal - input: " + input2;

        System.out.println("All simple removal tests passed!\n");
    }

    /**
     * Test replacement strategy
     */

    @Test
    public void testReplaceWithPrevious() {
        System.out.println("=== Testing Replace With Previous Strategy ===");
        ConsecutiveCharRemover remover = new ConsecutiveCharRemover(RemovalStrategy.REPLACE_WITH_PREVIOUS);

        // Test Case 1: abcccbad -> abbbad -> aad -> d
        String input1 = "abcccbad";
        String result1 = remover.process(input1);
        System.out.println("Input: " + input1 + ", Output: " + result1);
        assert result1.equals("d") : "Test failed for replace with previous - input: " + input1;

        // Test Case 2: aabcccbbad -> aabbbad -> aaad -> d
        String input2 = "aabcccbbad";
        String result2 = remover.process(input2);
        System.out.println("Input: " + input2 + ", Output: " + result2);
        assert result2.equals("d") : "Test failed for replace with previous - input: " + input2;

        // Test Case 3: The case where there is no previous character at the beginning
        String input3 = "aaabc";
        String result3 = remover.process(input3);
        System.out.println("Input: " + input3 + ", Output: " + result3);
        assert result3.equals("bc") : "Test failed for replace with previous - input: " + input3;

        System.out.println("All replace with previous tests passed!\n");
    }

    /**
     * Testing edge cases
     */

    @Test
    public void testEdgeCases() {
        System.out.println("=== Testing Edge Cases ===");
        ConsecutiveCharRemover simpleRemover = new ConsecutiveCharRemover(RemovalStrategy.SIMPLE_REMOVAL);
        ConsecutiveCharRemover replaceRemover = new ConsecutiveCharRemover(RemovalStrategy.REPLACE_WITH_PREVIOUS);

        // Testing for an empty string
        String emptyInput = "";
        String emptyResult1 = simpleRemover.process(emptyInput);
        String emptyResult2 = replaceRemover.process(emptyInput);
        assert emptyResult1.equals("") : "Empty input test failed for simple removal";
        assert emptyResult2.equals("") : "Empty input test failed for replace with previous";
        System.out.println("Empty input test passed");

        // Test for no consecutive characters
        String noConsecutive = "abcde";
        String noConsecutiveResult1 = simpleRemover.process(noConsecutive);
        String noConsecutiveResult2 = replaceRemover.process(noConsecutive);
        assert noConsecutiveResult1.equals("abcde") : "No consecutive test failed for simple removal";
        assert noConsecutiveResult2.equals("abcde") : "No consecutive test failed for replace with previous";
        System.out.println("No consecutive test passed");

        // Test all the same characters
        String allSame = "aaaaa";
        String allSameResult1 = simpleRemover.process(allSame);
        String allSameResult2 = replaceRemover.process(allSame);
        assert allSameResult1.equals("") : "All same test failed for simple removal";
        assert allSameResult2.equals("") : "All same test failed for replace with previous";
        System.out.println("All same test passed");

        System.out.println("All edge case tests passed!\n");
    }
}
