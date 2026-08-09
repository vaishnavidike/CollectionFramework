package com.linkcode.TreeMap;
import java.util.TreeMap;

public class DictionaryExample {

    public static void main(String[] args) {

        TreeMap<String, String> dictionary = new TreeMap<>();

        dictionary.put("Java", "Programming Language");
        dictionary.put("Apple", "A fruit");
        dictionary.put("Car", "A vehicle");
        dictionary.put("Ball", "Used in games");

        System.out.println("---- Dictionary (Sorted) ----");

        for (String word : dictionary.keySet()) {
            System.out.println(word + " : " + dictionary.get(word));
        }
    }
}