package main.java;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractSortingAlgoritm<A extends Comparable<A>> {
    abstract void sort(A[] arr) throws Exception;

    abstract void sortInteger(Integer[] arr) throws Exception;

    String[] values = {"m", "j", "k", "l", "e", "n", "c", "d", "b", "g", "h", "i", "f", "o", "p", "a"};
    Integer[] intValues = {5, 8, 15, 16, 1, 2, 9, 10, 11, 6, 7, 13, 14, 3, 4, 12};
    private static final String SORT_METHOD_INSERTION = "i";
    private static final String SORT_METHOD_QUICK = "q";
    private static final String COLOR_BLACK = "b";
    private static final String COLOR_WHITE = "w";
    private static final String SPEED = "s";


    static String getArgumentValue(String[] args, String key) {
        for (String arg : args) {
            if (arg.startsWith(key + "=")) {
                return arg.substring(arg.indexOf('=') + 1);
            }
        }
        return null;
    }

    static boolean validArgument(String arg, String[] validArguments) {
        for (String arguments : validArguments) {
            if (arguments.equals(arguments)) {
                return true;
            }
        }
        return false;
    }

    static String[] generateArgs() {
        String[] args = new String[901];
        for (int i = 100; i <= 1000; i++) {
            args[i - 100] = String.valueOf(i);
        }

        return args;
    }


    static String getSortMethodDisplayName(String sortMethod) {
        return switch (sortMethod) {
            case SORT_METHOD_INSERTION -> "Insertion Sort";
            case SORT_METHOD_QUICK -> "Quick Sort";
            default -> "Invalid";
        };
    }

    static String getColorDisplayName(String color) {
        return switch (color) {
            case COLOR_BLACK -> "Black";
            case COLOR_WHITE -> "White";
            default -> "Invalid";
        };
    }

    int partitionCharacters(A[] arr, int low, int high) {
        A pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j].compareTo(pivot) < 0) {
                i++;
                A temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        A temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    int partitionNumbers(Integer[] arr, int low, int high) {
        Integer arrHigh = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j].compareTo(arrHigh) < 0) {
                i++;
                Integer temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Integer temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
}
