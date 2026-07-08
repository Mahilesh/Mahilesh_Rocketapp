package com.example.rocketapp;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RocketAppTest {
    @Test
    void shouldBuildDynamicLaunchMessage() {
        String message = RocketApp.buildLaunchMessage("Atlas");
        assertTrue(message.contains("Atlas"));
        assertTrue(message.contains("launch"));
    }
}
