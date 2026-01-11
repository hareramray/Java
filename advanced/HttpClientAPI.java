/**
 * ============================================================================
 * HTTP CLIENT API - Modern HTTP with java.net.http Package
 * ============================================================================
 * HTTP/1.1 and HTTP/2 client with sync/async operations.
 * 
 * @author Hareram Ray
 * @version 1.0
 * @since 2026-01-11
 */
import java.net.*;
import java.net.http.*;
import java.net.http.HttpResponse.*;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import java.io.*;

public class HttpClientAPI {

    public static void main(String[] args) throws Exception {
        
        // =====================================================================
        // SECTION 1: CREATING HTTP CLIENT
        // =====================================================================
        System.out.println("=".repeat(60));
        System.out.println("SECTION 1: CREATING HTTP CLIENT");
        System.out.println("=".repeat(60));
        
        // Default client
        HttpClient defaultClient = HttpClient.newHttpClient();
        System.out.println("Default client created");
        
        // Configured client
        HttpClient customClient = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_2)
            .followRedirects(HttpClient.Redirect.NORMAL)
            .connectTimeout(Duration.ofSeconds(10))
            .build();
        System.out.println("Custom client: HTTP/2, follows redirects, 10s timeout");
        
        // =====================================================================
        // SECTION 2: SIMPLE GET REQUEST
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 2: SIMPLE GET REQUEST");
        System.out.println("=".repeat(60));
        
        // Create request
        HttpRequest getRequest = HttpRequest.newBuilder()
            .uri(URI.create("https://httpbin.org/get"))
            .GET()  // Default method
            .build();
        
        // Send synchronously
        HttpResponse<String> response = customClient.send(
            getRequest, 
            BodyHandlers.ofString()
        );
        
        System.out.println("Status: " + response.statusCode());
        System.out.println("Headers: " + response.headers().map().keySet());
        System.out.println("Body (first 200 chars): " + 
            response.body().substring(0, Math.min(200, response.body().length())) + "...");
        
        // =====================================================================
        // SECTION 3: REQUEST WITH HEADERS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 3: REQUEST WITH HEADERS");
        System.out.println("=".repeat(60));
        
        HttpRequest headerRequest = HttpRequest.newBuilder()
            .uri(URI.create("https://httpbin.org/headers"))
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
            .header("X-Custom-Header", "CustomValue")
            .header("User-Agent", "Java-HttpClient/1.0")
            .GET()
            .build();
        
        HttpResponse<String> headerResponse = customClient.send(
            headerRequest, 
            BodyHandlers.ofString()
        );
        
        System.out.println("Status: " + headerResponse.statusCode());
        System.out.println("Response: " + headerResponse.body());
        
        // =====================================================================
        // SECTION 4: POST REQUEST
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 4: POST REQUEST");
        System.out.println("=".repeat(60));
        
        // JSON body
        String jsonBody = """
            {
                "name": "John Doe",
                "email": "john@example.com",
                "age": 30
            }
            """;
        
        HttpRequest postRequest = HttpRequest.newBuilder()
            .uri(URI.create("https://httpbin.org/post"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
            .build();
        
        HttpResponse<String> postResponse = customClient.send(
            postRequest, 
            BodyHandlers.ofString()
        );
        
        System.out.println("POST Status: " + postResponse.statusCode());
        System.out.println("POST Response (first 300 chars): " + 
            postResponse.body().substring(0, Math.min(300, postResponse.body().length())) + "...");
        
        // =====================================================================
        // SECTION 5: ASYNC REQUESTS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 5: ASYNC REQUESTS");
        System.out.println("=".repeat(60));
        
        HttpRequest asyncRequest = HttpRequest.newBuilder()
            .uri(URI.create("https://httpbin.org/delay/1"))
            .timeout(Duration.ofSeconds(5))
            .GET()
            .build();
        
        long startTime = System.currentTimeMillis();
        
        CompletableFuture<HttpResponse<String>> futureResponse = 
            customClient.sendAsync(asyncRequest, BodyHandlers.ofString());
        
        System.out.println("Request sent, doing other work...");
        Thread.sleep(500);
        System.out.println("Still doing other work...");
        
        // Wait for response
        HttpResponse<String> asyncResponse = futureResponse.join();
        long elapsed = System.currentTimeMillis() - startTime;
        
        System.out.println("Async Status: " + asyncResponse.statusCode());
        System.out.println("Total time: " + elapsed + "ms");
        
        // =====================================================================
        // SECTION 6: MULTIPLE CONCURRENT REQUESTS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 6: CONCURRENT REQUESTS");
        System.out.println("=".repeat(60));
        
        List<URI> uris = List.of(
            URI.create("https://httpbin.org/uuid"),
            URI.create("https://httpbin.org/ip"),
            URI.create("https://httpbin.org/user-agent")
        );
        
        long concurrentStart = System.currentTimeMillis();
        
        List<CompletableFuture<HttpResponse<String>>> futures = uris.stream()
            .map(uri -> HttpRequest.newBuilder().uri(uri).GET().build())
            .map(req -> customClient.sendAsync(req, BodyHandlers.ofString()))
            .toList();
        
        // Wait for all
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
        
        long concurrentElapsed = System.currentTimeMillis() - concurrentStart;
        
        System.out.println("All " + futures.size() + " requests completed in " + 
            concurrentElapsed + "ms");
        
        futures.forEach(f -> {
            try {
                HttpResponse<String> r = f.get();
                System.out.println("  " + r.uri().getPath() + ": " + 
                    r.body().substring(0, Math.min(50, r.body().length())) + "...");
            } catch (Exception e) {
                System.out.println("  Error: " + e.getMessage());
            }
        });
        
        // =====================================================================
        // SECTION 7: RESPONSE BODY HANDLERS
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 7: RESPONSE BODY HANDLERS");
        System.out.println("=".repeat(60));
        
        System.out.println("Available BodyHandlers:");
        System.out.println("  - ofString() - Response as String");
        System.out.println("  - ofInputStream() - Response as InputStream");
        System.out.println("  - ofByteArray() - Response as byte[]");
        System.out.println("  - ofFile(Path) - Save directly to file");
        System.out.println("  - ofLines() - Response as Stream<String>");
        System.out.println("  - discarding() - Ignore body");
        
        // Lines example
        HttpRequest linesRequest = HttpRequest.newBuilder()
            .uri(URI.create("https://httpbin.org/robots.txt"))
            .GET()
            .build();
        
        HttpResponse<java.util.stream.Stream<String>> linesResponse = 
            customClient.send(linesRequest, BodyHandlers.ofLines());
        
        System.out.println("\nRobots.txt lines:");
        linesResponse.body().limit(5).forEach(line -> System.out.println("  " + line));
        
        // =====================================================================
        // SECTION 8: ERROR HANDLING
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 8: ERROR HANDLING");
        System.out.println("=".repeat(60));
        
        // Handle different status codes
        HttpRequest errorRequest = HttpRequest.newBuilder()
            .uri(URI.create("https://httpbin.org/status/404"))
            .GET()
            .build();
        
        HttpResponse<String> errorResponse = customClient.send(
            errorRequest, 
            BodyHandlers.ofString()
        );
        
        System.out.println("Status: " + errorResponse.statusCode());
        
        // Check status
        int status = errorResponse.statusCode();
        if (status >= 200 && status < 300) {
            System.out.println("Success!");
        } else if (status >= 400 && status < 500) {
            System.out.println("Client error: " + status);
        } else if (status >= 500) {
            System.out.println("Server error: " + status);
        }
        
        // Async error handling
        HttpRequest badRequest = HttpRequest.newBuilder()
            .uri(URI.create("https://httpbin.org/status/500"))
            .GET()
            .build();
        
        customClient.sendAsync(badRequest, BodyHandlers.ofString())
            .thenApply(r -> {
                if (r.statusCode() >= 400) {
                    throw new RuntimeException("HTTP Error: " + r.statusCode());
                }
                return r;
            })
            .exceptionally(e -> {
                System.out.println("Caught exception: " + e.getMessage());
                return null;
            })
            .join();
        
        // =====================================================================
        // SECTION 9: PRACTICAL EXAMPLES
        // =====================================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SECTION 9: PRACTICAL EXAMPLES");
        System.out.println("=".repeat(60));
        
        // Simple API client pattern
        ApiClient api = new ApiClient("https://httpbin.org");
        
        String uuid = api.get("/uuid");
        System.out.println("UUID: " + uuid);
        
        String postResult = api.post("/post", "{\"action\":\"test\"}");
        System.out.println("POST result received (" + postResult.length() + " chars)");
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("PROGRAM COMPLETE");
        System.out.println("=".repeat(60));
    }
}

// Simple API client wrapper
class ApiClient {
    private final HttpClient client;
    private final String baseUrl;
    
    public ApiClient(String baseUrl) {
        this.baseUrl = baseUrl;
        this.client = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_2)
            .connectTimeout(Duration.ofSeconds(10))
            .build();
    }
    
    public String get(String path) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(baseUrl + path))
            .header("Accept", "application/json")
            .GET()
            .build();
        
        return client.send(request, HttpResponse.BodyHandlers.ofString()).body();
    }
    
    public String post(String path, String body) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(baseUrl + path))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(body))
            .build();
        
        return client.send(request, HttpResponse.BodyHandlers.ofString()).body();
    }
}
