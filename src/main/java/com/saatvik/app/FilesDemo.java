package com.saatvik.app;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.stream.Stream;

public class FilesDemo {

    public static void main(String[] args) throws IOException {
        Path tempFile = Files.createTempFile(null,null);
        Files.writeString(tempFile, """
        Hello World
        I am Birudeo Garande
        How are you guys doing.
        """, StandardCharsets.UTF_8, StandardOpenOption.CREATE);

        System.out.println(tempFile.getFileName().toUri());
        try (Stream<String> lines = Files.lines(tempFile, StandardCharsets.UTF_8)) {
            lines.forEach(System.out::println);
        }finally {
            System.out.println(Files.deleteIfExists(tempFile));
        }
    }
}
