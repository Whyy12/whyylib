package dev.whyy.client.data.adapters;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import dev.whyy.client.data.FormatAdapter;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class JsonAdapter implements FormatAdapter<JsonElement> {
    private final Gson gson = new Gson();

    @Override
    public DynamicOps<JsonElement> ops() {
        return JsonOps.INSTANCE;
    }

    @Override
    public JsonElement readFromDisk(Path path) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            return JsonParser.parseReader(reader);
        }
    }

    @Override
    public void writeToDisk(Path path, JsonElement data) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            writer.write(gson.toJson(data));
        }
    }
}
