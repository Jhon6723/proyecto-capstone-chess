package main.test;

import main.java.InsertionSort;
import main.java.Main;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

public class InsertionSortTest {
    @Test
    public void testSortAscendingOrder() throws Exception {
        InsertionSort<String> insertionSort = new InsertionSort<>();
        String[] arr = {"m", "j", "k", "l", "e", "n", "c", "d", "b", "g", "h", "i", "f", "o", "p", "a"};
        insertionSort.sort(arr);
        String[] expected = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p"};
        assertArrayEquals(expected, arr);
    }
    @Test
    public void testSortIntegerAscendingOrder() throws Exception {
        InsertionSort<Integer> insertionSort = new InsertionSort<>();
        Integer[] arr = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        insertionSort.sortInteger(arr);
        Integer[] expected = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        assertArrayEquals(expected, arr);
    }


}
