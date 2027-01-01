import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.InputStream;

import core.GameEngine;

public class Main {
    private static final int PORT = 8080;
    private static final Path FRONTEND_DIR = Path.of("F:/space-impact-game/frontend");

    public static void main(String[] args) throws IOException {
        GameEngine engine = new GameEngine();

        
       new Thread(() -> {
        long lastTime = System.nanoTime();

        while (true) {
            long now = System.nanoTime();
            double deltaTime = (now - lastTime) / 1000000000.0;
            lastTime = now ;

            engine.update(deltaTime);

            try {
                Thread.sleep(16);
            } catch(InterruptedException e) {
                break;
            }
        }
       }).start();

        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);

      
        server.createContext("/", exchange -> serveFile(exchange, "index.html", "text/html"));
        server.createContext("/style.css", exchange -> serveFile(exchange, "style.css", "text/css"));
        server.createContext("/game.js", exchange -> serveFile(exchange, "game.js", "application/javascript"));
       
        server.createContext("/state", exchange -> {
       
        sendText(exchange, 200, "application/json", engine.getStateJson());
        }); 

        
        server.createContext("/input", exchange -> {


            String body = readBody(exchange);
            String[] parts = body.trim().split("=");
            if (parts.length == 2) {
                String key = parts[0].trim();
                boolean pressed = Boolean.parseBoolean(parts[1].trim());
                engine.setInput(key, pressed);
                }

            sendText(exchange, 200, "text/plain", "OK");
        });

       
        server.start();
        System.out.println("Server running at http://localhost:" + PORT);
    }

    private static void serveFile(HttpExchange exchange, String fileName, String contentType) throws IOException {
        Path filePath = FRONTEND_DIR.resolve(fileName);
        if (!Files.exists(filePath)) {
            sendText(exchange, 404, "text/plain", "File not found: " + fileName);
            return;
        }
        byte[] bytes = Files.readAllBytes(filePath);
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(200, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
    private static String readBody(HttpExchange exchange) throws IOException {
        try (InputStream is = exchange.getRequestBody()) {
            return new String(is.readAllBytes(), StandardCharsets.UTF_8).trim();
        }
    }
      

    private static void sendText(HttpExchange exchange, int statusCode, String contentType, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(statusCode, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}
