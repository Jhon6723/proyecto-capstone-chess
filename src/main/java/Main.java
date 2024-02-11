package main.java;

import java.util.Arrays;

import static main.java.AbstractSortingAlgoritm.*;

public class Main {
    public static void main(String[] args) throws Exception {
        final String TYPE_CHARACTER = "c";
        AbstractSortingAlgoritm<String> insertionSort = new InsertionSort<>();
        String[] strings =  insertionSort.values;
        Integer[] integers = insertionSort.intValues;
        AbstractSortingAlgoritm<String> quickSort = new QuickSort<>(strings, 0, strings.length -1);
        String argumentValue = AbstractSortingAlgoritm.getArgumentValue(args, "a");
        String typeMethod = AbstractSortingAlgoritm.getArgumentValue(args, "t");
        String  color = AbstractSortingAlgoritm.getArgumentValue(args, "o");

        if (!validArgument(argumentValue, new String[]{"i", "q"}) || !validArgument(typeMethod, new String[]{"c", "n"}) || !validArgument(color, new String[]{"b", "w"})) {
            System.out.println(StringEnums.ORDENAMENT.values);
            System.out.println(StringEnums.TYPE.values);
            System.out.println(StringEnums.COLOR.values);
            System.out.println(StringEnums.VUALUES.values);
            System.out.println(StringEnums.INVALID_VALUES.values);
        }
        else if (typeMethod.equals(TYPE_CHARACTER)) {
            System.out.println("Ordenamiento: [" + getSortMethodDisplayName(argumentValue) + "]");
            System.out.println("Tipo: [Caracter]");
            System.out.println("Color: [" + getColorDisplayName(color) + "]");
            System.out.println("Valores: " + Arrays.toString(strings));
            if (argumentValue.equals("i")) {
                insertionSort.sort(strings);
            } else {
                quickSort.sort(strings);
            }
            System.out.println("Ordenamiento: " + Arrays.toString(strings));
        } else {
            System.out.println("Ordenamiento: [" + getSortMethodDisplayName(argumentValue) + "]");
            System.out.println("Tipo: [Numerico]");
            System.out.println("Color: [" + getColorDisplayName(color) + "]");
            System.out.println("Valores: " + Arrays.toString(integers));
            if (argumentValue.equals("i")) {
                insertionSort.sortInteger(integers);
            } else {
                quickSort.sortInteger(integers);
            }
            System.out.println("Ordenamiento: " + Arrays.toString(integers));
        }
    }
}
