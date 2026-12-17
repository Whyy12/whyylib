package dev.whyy.client.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileStore<T> {
    private final Path path;
    private final Codec<T> codec;
    private final FormatAdapter<?> adapter;

    public FileStore(Path path, Codec<T> codec, FormatAdapter<?> adapter) {
        this.path = path;
        this.codec = codec;
        this.adapter = adapter;
    }

    public T load() throws IOException {
        return load(adapter);
    }

    public <F> T load(FormatAdapter<F> format) throws IOException {
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        F rawData = format.readFromDisk(path);

        return codec.parse(format.ops(), rawData).getOrThrow();
    }

    public void save(T data) throws IOException {
        save(adapter, data);
    }

    public <F> void save(FormatAdapter<F> format, T data) throws IOException {
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        F encodedData = codec.encodeStart(format.ops(), data).getOrThrow();

        format.writeToDisk(path, encodedData);
    }
}