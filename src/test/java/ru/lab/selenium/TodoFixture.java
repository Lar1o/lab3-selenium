package ru.lab.selenium;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

final class TodoFixture implements AutoCloseable {
    private static final String PAGE = "/sample-to-do-app.html";
    private final HttpServer server;

    private TodoFixture(HttpServer server) {
        this.server = server;
    }

    static TodoFixture start() throws IOException {
        String page = new String(resourceBytes(PAGE), StandardCharsets.UTF_8)
                .replace("https://ajax.googleapis.com/ajax/libs/angularjs/1.8.2/angular.min.js",
                        "/vendor/angular.min.js")
                .replace("https://cdn.tailwindcss.com", "/vendor/tailwind.js");
        byte[] angular = resourceBytes("/vendor/angular.min.js");
        byte[] tailwind = resourceBytes("/vendor/tailwind.js");

        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        serve(server, PAGE, "text/html", page.getBytes(StandardCharsets.UTF_8));
        serve(server, "/vendor/angular.min.js", "text/javascript", angular);
        serve(server, "/vendor/tailwind.js", "text/javascript", tailwind);
        server.start();
        return new TodoFixture(server);
    }

    String url() {
        return "http://127.0.0.1:" + server.getAddress().getPort() + PAGE;
    }

    @Override
    public void close() {
        server.stop(0);
    }

    private static byte[] resourceBytes(String path) throws IOException {
        try (InputStream resource = TodoFixture.class.getResourceAsStream(path)) {
            return Objects.requireNonNull(resource, "В ресурсах проекта должен быть файл " + path)
                    .readAllBytes();
        }
    }

    private static void serve(HttpServer server, String path, String type, byte[] content) {
        server.createContext(path, exchange -> {
            try (exchange) {
                exchange.getResponseHeaders().set("Content-Type", type + "; charset=UTF-8");
                exchange.sendResponseHeaders(200, content.length);
                exchange.getResponseBody().write(content);
            }
        });
    }
}
