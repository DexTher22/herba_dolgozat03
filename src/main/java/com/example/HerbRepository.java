/*
 * File: HerbRepository.java
 * Author: Magyar Márk
 * Copyright: 2026, Magyar Márk
 * Group: Szoft II/N
 * Date: 2026-12-25
 * Github: https://github.com/DexTher22/herba_dolgozat03
 * Licenc: MIT
 */
package com.example;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class HerbRepository implements Repository {
    private final String url = "http://localhost:8000/api/herbs";

    @Override
    public List<Herb> getHerbs() throws Exception {
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5))
                .build();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("HTTP hiba: " + response.statusCode());
        }

        JsonObject result = JsonParser.parseString(response.body()).getAsJsonObject();
        if (!result.get("success").getAsBoolean()) {
            throw new IOException("Sikertelen adatlekérdezés.");
        }

        List<Herb> herbs = new ArrayList<>();
        for (JsonElement element : result.getAsJsonArray("data")) {
            JsonObject herb = element.getAsJsonObject();
            herbs.add(new Herb(herb.get("id").getAsInt(), herb.get("name").getAsString()));
        }
        return herbs;
    }
}
