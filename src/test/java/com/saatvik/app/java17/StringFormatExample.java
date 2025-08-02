package com.saatvik.app.java17;

public class StringFormatExample {
    public static void main(String[] args) {
        var message= formatString("Birudeo");
        System.out.println(message);
         message= formatString("Saatvik");
        System.out.println(message);

        var greeting = "Hello Birudeo & Saatvik!";
        System.out.println(greeting);
    }

    private static String formatString(String name) {
        return "My Name is %s".formatted(name);
    }
}
