import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class Server {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        server.createContext("/api/hello", new HelloHandler());
        server.createContext("/api/test", new TestHandler());
        server.createContext("/api/jobs", new JobsHandler());
        server.createContext("/api/auth/register", new RegisterHandler());
        
        server.setExecutor(null);
        server.start();
        
        System.out.println("========================================");
        System.out.println("WORK-STUDY BACKEND IS RUNNING!");
        System.out.println("http://localhost:8080/api/hello");
        System.out.println("http://localhost:8080/api/test");
        System.out.println("http://localhost:8080/api/jobs");
        System.out.println("========================================");
        System.out.println("Press Ctrl+C to stop the server");
    }
    
    static class HelloHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String response = "Hello from Work-Study Management System!";
            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
            System.out.println("GET /api/hello - 200 OK");
        }
    }
    
    static class TestHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String response = "{\"message\":\"Backend is working!\",\"status\":\"success\"}";
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
            System.out.println("GET /api/test - 200 OK");
        }
    }
    
    static class JobsHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            String response = "["
                + "{\"id\":1,\"title\":\"Library Assistant\",\"department\":\"Library\",\"hourlyRate\":15.50,\"status\":\"open\"},"
                + "{\"id\":2,\"title\":\"IT Support\",\"department\":\"IT\",\"hourlyRate\":18.00,\"status\":\"open\"},"
                + "{\"id\":3,\"title\":\"Research Assistant\",\"department\":\"Psychology\",\"hourlyRate\":17.50,\"status\":\"open\"}"
                + "]";
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
            System.out.println("GET /api/jobs - 200 OK");
        }
    }
    
    static class RegisterHandler implements HttpHandler {
        public void handle(HttpExchange exchange) throws IOException {
            if ("POST".equals(exchange.getRequestMethod())) {
                InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8);
                BufferedReader br = new BufferedReader(isr);
                String body = br.readLine();
                
                String response = "{\"message\":\"User registered successfully\",\"userId\":1,\"status\":\"success\"}";
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
                System.out.println("POST /api/auth/register - 200 OK");
            }
        }
    }
}