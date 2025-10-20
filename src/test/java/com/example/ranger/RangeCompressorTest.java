package com.example.ranger;

import com.example.ranger.impl.RangeCompressorImpl;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import java.util.Arrays;
import java.util.List;

public class RangeCompressorTest {

    private final RangeCompressor rangeCompressor = new RangeCompressorImpl();

    @Test
    public void testSingleNumber() {
        List<Integer> numbers = Arrays.asList(1);
        String result = rangeCompressor.compress(numbers);
        assertEquals("1", result);
    }

    @Test
    public void testTwoNonSequentialNumbers() {
        List<Integer> numbers = Arrays.asList(1, 3);
        String result = rangeCompressor.compress(numbers);
        assertEquals("1, 3", result);
    }

    @Test
    public void testTwoSequentialNumbers() {
        List<Integer> numbers = Arrays.asList(1, 2);
        String result = rangeCompressor.compress(numbers);
        assertEquals("1-2", result);
    }

    @Test
    public void testMultipleSequentialNumbers() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 5, 6, 7);
        String result = rangeCompressor.compress(numbers);
        assertEquals("1-3, 5-7", result);
    }

    @Test
    public void testComplexRange() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 5, 6, 8, 9, 10);
        String result = rangeCompressor.compress(numbers);
        assertEquals("1-3, 5-6, 8-10", result);
    }

    @Test
    public void testEmptyList() {
        List<Integer> numbers = Arrays.asList();
        String result = rangeCompressor.compress(numbers);
        assertEquals("", result);
    }

    @Test
    public void testSingleRangeWithGaps() {
        List<Integer> numbers = Arrays.asList(1, 2, 4, 5, 6, 8);
        String result = rangeCompressor.compress(numbers);
        assertEquals("1-2, 4-6, 8", result);
    }

    @Test
    public void testCustomArray() {
        List<Integer> numbers = Arrays.asList(1, 3, 6, 7, 8, 12, 13, 14, 15, 21, 22, 23, 24, 31);
        String result = rangeCompressor.compress(numbers);
        assertEquals("1, 3, 6-8, 12-15, 21-24, 31", result);
    }

    @Test
    public void testNullInput() {
        String result = rangeCompressor.compress(null);
        assertEquals("", result);
    }

    @Test
    public void testUnsortedNumbers() {
        List<Integer> numbers = Arrays.asList(5, 1, 3, 2, 4);
        String result = rangeCompressor.compress(numbers);
        assertEquals("1-5", result);
    }

    @Test
    public void testDuplicateNumbers() {
        List<Integer> numbers = Arrays.asList(1, 1, 2, 2, 3, 4, 4, 5);
        String result = rangeCompressor.compress(numbers);
        assertEquals("1-5", result);
    }

    @Test
    public void testNegativeNumbers() {
        List<Integer> numbers = Arrays.asList(-3, -2, -1, 1, 2, 3);
        String result = rangeCompressor.compress(numbers);
        assertEquals("-3--1, 1-3", result);
    }

    @Test
    public void testLargeGaps() {
        List<Integer> numbers = Arrays.asList(1, 100, 200, 201, 202);
        String result = rangeCompressor.compress(numbers);
        assertEquals("1, 100, 200-202", result);
    }
}