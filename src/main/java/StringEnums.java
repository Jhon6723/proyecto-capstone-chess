package main.java;

public enum StringEnums {
    ORDENAMENT("Ordenamiento: Invalido"),
    TYPE("Tipo: Invalido"),
    COLOR("Color: Invalido"),
    VUALUES("Valores: []"),
    INVALID_VALUES("Valores: Invalidos");

    String values;

    StringEnums(String values) {
        this.values = values;
    }
}
