package com.example.rocketapp;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class RocketWebServer {
    public static void main(String[] args) throws Exception {
        String rocketName = args.length > 0 ? args[0] : "Falcon";
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", new RocketHandler(rocketName));
        server.setExecutor(null);
        server.start();
        System.out.println("Server started on http://localhost:8080/");
    }

    static class RocketHandler implements HttpHandler {
        private final String rocketName;

        RocketHandler(String rocketName) {
            this.rocketName = rocketName;
        }

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = RocketApp.buildLaunchMessage(rocketName);
            byte[] bytes = response.getBytes();
            exchange.getResponseHeaders().add("Content-Type", "text/plain; charset=UTF-8");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        }
    }
}
