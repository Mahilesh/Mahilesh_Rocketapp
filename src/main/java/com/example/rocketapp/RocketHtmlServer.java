package com.example.rocketapp;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class RocketHtmlServer {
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
            String html = """
                    <!DOCTYPE html>
                    <html lang=\"en\">
                    <head>
                      <meta charset=\"UTF-8\">
                      <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">
                      <title>Rocket Launch</title>
                      <style>
                        body {
                          margin: 0;
                          font-family: Arial, sans-serif;
                          background: linear-gradient(180deg, #071b3d 0%, #0d2f59 45%, #1a4b7a 100%);
                          color: white;
                          display: flex;
                          justify-content: center;
                          align-items: center;
                          height: 100vh;
                          overflow: hidden;
                        }
                        .panel {
                          text-align: center;
                          padding: 30px;
                          background: rgba(0,0,0,0.25);
                          border-radius: 20px;
                          box-shadow: 0 10px 30px rgba(0,0,0,0.3);
                        }
                        .rocket {
                          font-size: 80px;
                          display: inline-block;
                          animation: bob 1.2s ease-in-out infinite;
                          transform-origin: center;
                        }
                        .trail {
                          height: 8px;
                          width: 120px;
                          margin: 10px auto;
                          background: linear-gradient(90deg, transparent, orange, transparent);
                          animation: glow 0.8s linear infinite;
                        }
                        @keyframes bob {
                          0%, 100% { transform: translateY(0px); }
                          50% { transform: translateY(-35px); }
                        }
                        @keyframes glow {
                          0% { opacity: 0.4; }
                          50% { opacity: 1; }
                          100% { opacity: 0.4; }
                        }
                      </style>
                    </head>
                    <body>
                      <div class=\"panel\">
                        <div class=\"rocket\">🚀</div>
                        <div class=\"trail\"></div>
                        <h1>Rocket Launch</h1>
                        <p>""" + RocketApp.buildLaunchMessage(rocketName) + """
                        </p>
                      </div>
                    </body>
                    </html>
                    """;

            byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().add("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        }
    }
}
