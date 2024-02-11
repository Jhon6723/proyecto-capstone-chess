package main.java;

public class QuickSort<A extends Comparable<A>> extends AbstractSortingAlgoritm<A> {
    int low,high;
    A[] arr;

    public QuickSort(A[] arr, int low, int high) {

        this.low = low;
        this.high = high;
        this.arr = arr;

    }

    @Override
    void sort(A[] arr) throws Exception {
        if (low < high) {
            int partitioned = partitionCharacters(arr, low, high);
            new QuickSort(arr, low, partitioned - 1);
            new QuickSort(arr, partitioned + 1, high);
        }
        if (low < high) {
            int partitioned = partitionCharacters(arr, low, high);
            new QuickSort(arr, low, partitioned - 1);
            new QuickSort(arr, partitioned + 1, high);
        }
    }

    @Override
    void sortInteger(Integer[] arr) throws Exception {
        if (low < high) {
            int partitioned = partitionNumbers(arr, low, high);
            new QuickSort(arr, low, partitioned - 1);
            new QuickSort(arr, partitioned + 1, high);
        }
        if (low < high) {
            int partitioned = partitionNumbers(arr, low, high);
            new QuickSort(arr, low, partitioned - 1);
            new QuickSort(arr, partitioned + 1, high);
        }
    }
}
