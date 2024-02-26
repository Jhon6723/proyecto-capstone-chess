package main.java;

import java.util.Arrays;

import static main.java.AbstractSortingAlgoritm.*;

public class Main {
    public static void main(String[] args) throws Exception {
        final String TYPE_CHARACTER = "c";
        AbstractSortingAlgoritm<String> insertionSort = new InsertionSort<>();
        String[] strings = insertionSort.values;
        Integer[] integers = insertionSort.intValues;
        AbstractSortingAlgoritm<String> quickSort = new QuickSort<>(strings);
        String argumentValue = getArgumentValue(args, "a");
        String typeMethod = getArgumentValue(args, "t");
        String color = getArgumentValue(args, "o");
        String in = getArgumentValue(args, "in");
        String round = getArgumentValue(args, "r");
        String speed = getArgumentValue(args, "s");

        if (!validArgument(argumentValue, new String[]{"i", "q"}) || !validArgument(typeMethod, new String[]{"c", "n"}) || !validArgument(color, new String[]{"b", "w"}) || !validArgument(round, new String[]{"1", "2", "4", "6", "8", "10", "16"}) || !validArgument(speed, generateArgs())) {
            System.out.println(StringEnums.ORDENAMENT.values);
            System.out.println(StringEnums.TYPE.values);
            System.out.println(StringEnums.COLOR.values);
            System.out.println(StringEnums.VUALUES.values);
            System.out.println(StringEnums.INVALID_VALUES.values);
        } else if (typeMethod.equals(TYPE_CHARACTER)) {
            System.out.println("Ordenamiento: [" + getSortMethodDisplayName(argumentValue) + "]");
            System.out.println("Tipo: [Caracter]");
            System.out.println("Color: [" + getColorDisplayName(color) + "]");
            if (argumentValue.equals("i")) {
                insertionSort.sort(strings);
            } else if (argumentValue.equals("q")){
                quickSort.sort(strings);
            }
            try {
                if (in.equals("r")) {
                    if (round.equals("1") || round.equals("2") || round.equals("4") || round.equals("8") || round.equals("10") || round.equals("16")) {
                        switch (round) {
                            case "1", "2", "4", "8", "10" -> {
                                if (round != null){
                                    int roundInt = Integer.parseInt(round);
                                    int valuesToShow = Math.min(roundInt, strings.length);
                                    strings = Arrays.copyOf(strings, valuesToShow);
                                    System.out.println("Valores: " + Arrays.toString(strings));
                                    System.out.println("Ordenamiento: " + Arrays.toString(strings));
                                }
                            }
                        }
                    }else {
                        System.out.println("Ordenamiento: " + Arrays.toString(strings));
                        System.out.println("Valores: " + Arrays.toString(strings));
                    }
                }
            } catch (Exception except) {
                System.out.println("Ordenamiento: " + Arrays.toString(strings));
                System.out.println("Valores: " + Arrays.toString(strings));
            }

            if (speed == null) {
                System.out.println("Tiempo Total: " + "[Invalid]");
            } else {
                System.out.println("Tiempo Total: " + "[" + speed + "ms]");
            }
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
            if (speed == null) {
                System.out.println("Tiempo Total: " + "[Invalid]");
            } else {
                System.out.println("Tiempo Total: " + "[" + speed + "ms]");
            }
        }
    }
}
