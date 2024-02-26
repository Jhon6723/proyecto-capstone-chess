package main.test;

import static org.junit.Assert.assertArrayEquals;

import main.java.InsertionSort;
import main.java.QuickSort;
import org.junit.Test;


public class SortingAlgorithmTest {
    String[] values = {"m", "j", "k", "l", "e", "n", "c", "d", "b", "g", "h", "i", "f", "o", "p", "a"};
    Integer[] intValues = {5, 8, 15, 16, 1, 2, 9, 10, 11, 6, 7, 13, 14, 3, 4, 12};
    String[] expectedString = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p"};
    Integer[] expectedInteger = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16};


    InsertionSort<Integer> insertionSortInt = new InsertionSort<>();
    InsertionSort<String> insertionSortString = new InsertionSort<>();
    QuickSort<String> quickSortString = new QuickSort<>(values);
    QuickSort<Integer> quickSortInteger = new QuickSort<>(intValues);

    @Test
    public void testQuickSortString() throws Exception {
        quickSortString.sort(values);
        assertArrayEquals(expectedString, values);
    }
    @Test
    public void testQuickSortInteger() throws Exception {
        quickSortInteger.sort(intValues);
        assertArrayEquals(expectedInteger, intValues);
    }

    @Test
    public void testInsertionSortString() throws Exception {
        insertionSortString.sort(values);
        assertArrayEquals(expectedString, values);
    }
    @Test
    public void testInsertionSortInteger() throws Exception {
        insertionSortInt.sort(intValues);
        assertArrayEquals(expectedInteger, intValues);
    }
    @Test
    public void testArrayVoid() throws Exception {
        Integer[] emptyArray = {};
        Integer[] emptyArray2 = {};
        insertionSortInt.sort(emptyArray);
        quickSortInteger.sort(emptyArray2);
        assertArrayEquals(new Integer[]{}, emptyArray);
        assertArrayEquals(new Integer[]{}, emptyArray2);
    }
}

