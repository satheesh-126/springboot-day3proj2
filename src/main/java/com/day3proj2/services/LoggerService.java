package com.day3proj2.services;

import java.io.FileWriter;
import java.io.IOException;

public class LoggerService {

    public static void logError(String message) {

        try {
            FileWriter writer = new FileWriter("error.log", true);

            writer.write(message + "\n");

            writer.close();

        } catch (IOException e) {
            System.out.println("Error while logging");
        }
    }
}