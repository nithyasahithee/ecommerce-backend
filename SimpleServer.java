import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;

public class SimpleServer {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        server.createContext("/api/test", new TestHandler());
        server.createContext("/api/hello", new HelloHandler());
        server.createContext("/api/jobs", new JobsHandler());
        server.createContext("/api/auth/register", new RegisterHandler());
        
        server.setExecutor(null);
        server.start();
        
        System.out.println("========================================");
        System.out.println("SERVER IS RUNNING ON PORT 8080");
        System.out.println("========================================");
        System.out.println("Test with: curl http://localhost:8080/api/test");
        System.out.println("========================================");
    }
    
    static class TestHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String response = "{\"message\":\"Server is working!\"}";
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
            System.out.println("Request received: GET /api/test");
        }
    }
    
    static class HelloHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String response = "Hello from Work-Study System!";
            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
            System.out.println("Request received: GET /api/hello");
        }
    }
    
    static class JobsHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String response = "[{\"id\":1,\"title\":\"Library Assistant\",\"hourlyRate\":15.50},{\"id\":2,\"title\":\"IT Support\",\"hourlyRate\":18.00}]";
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
            System.out.println("Request received: GET /api/jobs");
        }
    }
    
    static class RegisterHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            if ("POST".equals(exchange.getRequestMethod())) {
                String response = "{\"message\":\"User registered successfully\",\"userId\":1}";
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
                System.out.println("Request received: POST /api/auth/register");
            }
        }
    }
}