package main.java;

public class InsertionSort<A extends Comparable<A>> extends AbstractSortingAlgoritm<A> {
    @Override
    public void sort(A[] arr) throws Exception {
        for (int i = 1; i < arr.length; i++) {
            A key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].compareTo(key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    @Override
    public void sortInteger(Integer[] arr) throws Exception {
        for (int i = 1; i < arr.length; i++) {
            Integer key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].compareTo(key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

}

