package ru.nsu.astakhov;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        test(new Encoding(List.of("0", "1", "01")));
        test(new Encoding(List.of("ab", "acb", "bc", "abac", "babbc")));

    }

    public static void test(Encoding encoding) {
        Decomposer decomposer = new Decomposer(encoding);
        boolean isUniquelyDecodable = decomposer.isUniquelyDecodable();

        if (isUniquelyDecodable) {
            System.out.println("Кодирование " + encoding.words() + " разделимо");
        }
        else {
            System.out.println("Кодирование " + encoding.words() + " неразделимо");
        }
    }
}