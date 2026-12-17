package dev.whyy.whyylib.client.data;

import com.mojang.serialization.DynamicOps;

import java.io.IOException;
import java.nio.file.Path;

public interface FormatAdapter<F> {
    DynamicOps<F> ops();
    F readFromDisk(Path path) throws IOException;
    void  writeToDisk(Path path, F data) throws IOException;
}