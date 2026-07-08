package com.example.rocketapp;

public class RocketApp {
    public static void main(String[] args) {
        String rocketName = args.length > 0 ? args[0] : "Falcon";
        System.out.println(buildLaunchMessage(rocketName));
    }

    public static String buildLaunchMessage(String rocketName) {
        return "launching dynamic rocket: " + rocketName + " -> mission control ready";
    }
}
