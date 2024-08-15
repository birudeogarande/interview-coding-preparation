package com.saatvik.app.java8;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Locale;


/**
 * Write a Java 8 program to calculate the age of a person in years given their birthday.
 * */
public class CalculateAge {
    public static void main(String[] args) {
        String birthday = "05/July/1992";
        int age = calculateAge(birthday);
        System.out.println(age);
    }

    private static int calculateAge(String birthdayString) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MMMM/yyyy");
       TemporalAccessor temporalAccessor = formatter.parse(birthdayString);
        LocalDate birthday = LocalDate.from(temporalAccessor);
        LocalDate dob = LocalDate.parse(birthdayString, formatter);
        System.out.println(Period.between(birthday, LocalDate.now()).getYears());
        return Period.between(dob, LocalDate.now()).getYears();
    }
}
