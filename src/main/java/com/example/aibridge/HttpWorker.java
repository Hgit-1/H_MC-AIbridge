package com.example.aibridge;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.ConcurrentLinkedQueue;

public class HttpWorker {

    private static final ConcurrentLinkedQueue<String> queue = new ConcurrentLinkedQueue<>();
    private static final HttpClient client = HttpClient.newHttpClient();

    public static void start() {
        Thread thread = new Thread(() -> {
            while (true) {
                String payload = queue.poll();
                if (payload != null) {
                    send(payload);
                }

                try {
                    Thread.sleep(10);
                } catch (InterruptedException ignored) {}
            }
        });

        thread.setDaemon(true);
        thread.start();
    }

    public static void enqueue(String json) {
        queue.add(json);
    }

    private static void send(String json) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://your-server/api/event"))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer YOUR_SECRET")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            client.sendAsync(request, HttpResponse.BodyHandlers.discarding());
        } catch (Exception ignored) {}
    }
}
