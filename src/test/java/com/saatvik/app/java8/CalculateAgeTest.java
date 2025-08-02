package com.saatvik.app.java8;


import org.junit.Test;


import java.util.Locale;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class CalculateAgeTest {

    @Test
    public void calculatesAgeCorrectlyForValidDate() {
        String birthday = "05/July/1992";
        int age = CalculateAge.calculateAge(birthday);
        assertEquals(33, age); // Adjust expected age based on the current year
    }

    @Test
    public void calculatesAgeCorrectlyForValidDateWithLocale() {
        String birthday = "05/July/1992";
        int age = CalculateAge.calculateAge(birthday, Locale.ENGLISH);
        assertEquals(33, age); // Adjust expected age based on the current year
    }

    @Test
   public void throwsExceptionForInvalidDateFormat() {
        String invalidBirthday = "1992-07-05";
        assertThrows(Exception.class, () -> CalculateAge.calculateAge(invalidBirthday));
    }

    @Test
    public void throwsExceptionForInvalidDateFormatWithLocale() {
        String invalidBirthday = "1992-07-05";
        assertThrows(Exception.class, () -> CalculateAge.calculateAge(invalidBirthday, Locale.ENGLISH));
    }

}