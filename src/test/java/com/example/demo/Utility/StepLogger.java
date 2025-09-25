package com.example.demo.Utility;

public class StepLogger {
    public static void log(String message) {
        System.out.println(message); // console
        if (ExtentListener.getExtent() != null) {
            ExtentListener.getExtent().info(message);
        }
    }
}
