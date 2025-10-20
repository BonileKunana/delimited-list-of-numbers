package com.example.ranger.impl;

import com.example.ranger.RangeCompressor;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of RangeCompressor that compresses a list of integers into a range string.
 * This implementation demonstrates Java 8 features including:
 * - Stream API for data processing
 * - Lambda expressions
 * - Method references
 * 
 * Time Complexity: O(n log n) due to sorting
 * Space Complexity: O(n) for storing distinct sorted numbers and ranges
 */
public class RangeCompressorImpl implements RangeCompressor {

    @Override
    public String compress(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return "";
        }

        // Use Java 8 Stream API to remove duplicates and sort
        List<Integer> sortedUniqueNumbers = numbers.stream()
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        List<String> ranges = new ArrayList<>();
        int start = sortedUniqueNumbers.get(0);
        int end = start;

        for (int i = 1; i < sortedUniqueNumbers.size(); i++) {
            int current = sortedUniqueNumbers.get(i);
            
            if (current == end + 1) {
                // Continue the current range
                end = current;
            } else {
                // End current range and start a new one
                ranges.add(formatRange(start, end));
                start = current;
                end = current;
            }
        }
        
        // Add the last range
        ranges.add(formatRange(start, end));

        return String.join(", ", ranges);
    }

    /**
     * Formats a range as a string.
     * If start equals end, returns a single number.
     * Otherwise, returns "start-end" format.
     */
    private String formatRange(int start, int end) {
        return start == end ? String.valueOf(start) : start + "-" + end;
    }
}