package main.java;

public class QuickSort<A extends Comparable<A>> extends AbstractSortingAlgoritm<A> {
    protected A[] arr;

    public QuickSort(A[] arr) {
        this.arr = arr;
    }

    @Override
    public void sort(A[] arr) throws Exception {
        sort(arr, 0, arr.length - 1);
    }

    private void sort(A[] arr, int low, int high) throws Exception {
        if (low < high) {
            int partitioned = partition(arr, low, high);
            sort(arr, low, partitioned - 1);
            sort(arr, partitioned + 1, high);
        }
    }

    @Override
    void sortInteger(Integer[] arr) throws Exception {
        sort(arr, 0, arr.length - 1);
    }

    private void sort(Integer[] arr, int low, int high) throws Exception {
        if (low < high) {
            int partitioned = partition(arr, low, high);
            sort(arr, low, partitioned - 1);
            sort(arr, partitioned + 1, high);
        }
    }

    private int partition(A[] arr, int low, int high) throws Exception {
        A pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j].compareTo(pivot) < 0) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private int partition(Integer[] arr, int low, int high) throws Exception {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private void swap(A[] arr, int i, int j) {
        A temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private void swap(Integer[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}

