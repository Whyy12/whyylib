package dev.whyy.test.client.data.adapters;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import dev.whyy.whyylib.client.data.adapters.JsonAdapter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class JsonAdapterTest {
    @TempDir
    Path tempDir;

    @Test
    void opsReturnsJsonOps() {
        JsonAdapter adapter = new JsonAdapter();

        assertSame(JsonOps.INSTANCE, adapter.ops());
    }

    @Test
    void writeAndReadRoundTripJson() throws IOException {
        Path path = tempDir.resolve("value.json");
        JsonAdapter adapter = new JsonAdapter();
        JsonElement expected = JsonParser.parseString("{\"name\":\"whyylib\",\"enabled\":true}");

        adapter.writeToDisk(path, expected);

        assertEquals(expected, adapter.readFromDisk(path));
        assertEquals("{\"name\":\"whyylib\",\"enabled\":true}", Files.readString(path));
    }
}
