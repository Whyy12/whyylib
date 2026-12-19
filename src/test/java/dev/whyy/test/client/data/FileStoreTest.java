package dev.whyy.test.client.data;

import com.google.gson.JsonElement;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import dev.whyy.whyylib.client.data.FileStore;
import dev.whyy.whyylib.client.data.FormatAdapter;
import dev.whyy.whyylib.client.data.adapters.JsonAdapter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FileStoreTest {
    @TempDir
    Path tempDir;

    @Test
    void saveCreatesParentDirectoriesAndWritesEncodedData() throws IOException {
        Path path = tempDir.resolve("nested/config/value.json");
        FileStore<String> store = new FileStore<>(path, Codec.STRING, new JsonAdapter());

        store.save("hello");

        assertTrue(Files.isRegularFile(path));
        assertEquals("\"hello\"", Files.readString(path));
    }

    @Test
    void loadReadsAndDecodesDataFromDisk() throws IOException {
        Path path = tempDir.resolve("config.json");
        Files.writeString(path, "\"hello\"");
        FileStore<String> store = new FileStore<>(path, Codec.STRING, new JsonAdapter());

        assertEquals("hello", store.load());
    }

    @Test
    void saveAndLoadCanUseAnExplicitFormatAdapter() throws IOException {
        Path path = tempDir.resolve("config.json");
        RecordingJsonAdapter adapter = new RecordingJsonAdapter();
        FileStore<String> store = new FileStore<>(path, Codec.STRING, new JsonAdapter());

        store.save(adapter, "hello");
        assertEquals("hello", store.load(adapter));
        assertEquals(1, adapter.readCount);
        assertEquals(1, adapter.writeCount);
    }

    private static final class RecordingJsonAdapter implements FormatAdapter<JsonElement> {
        private final JsonAdapter delegate = new JsonAdapter();
        private int readCount;
        private int writeCount;

        @Override
        public DynamicOps<JsonElement> ops() {
            return delegate.ops();
        }

        @Override
        public JsonElement readFromDisk(Path path) throws IOException {
            readCount++;
            return delegate.readFromDisk(path);
        }

        @Override
        public void writeToDisk(Path path, JsonElement data) throws IOException {
            writeCount++;
            delegate.writeToDisk(path, data);
        }
    }
}
