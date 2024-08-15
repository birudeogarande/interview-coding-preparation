package com.saatvik.app;

record Student(String name, int rollNumber){}
public class SwitchDemo {

    public static void main(String[] args) {
        Student student = new Student("Birudeo", 420);
        System.out.println(student);
        String day1 = checkDay(1);
        String day2 = checkDay(2);
        System.out.println(day1);
        System.out.println(day2);

        var name = "Saatvik";
        if (name instanceof String ex){
            System.out.println(ex.toUpperCase());
        }


    }

    private static String checkDay(int day) {
        return switch (day){
            case 1, 7 -> "Weekend";
            case 2, 3, 4, 5, 6 -> "Weekday";
            default -> throw new IllegalArgumentException(STR."Invalid day: \{day}");
        };
    }
}
