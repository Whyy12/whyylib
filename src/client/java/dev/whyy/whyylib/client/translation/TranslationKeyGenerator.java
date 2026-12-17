package dev.whyy.whyylib.client.translation;

import org.jspecify.annotations.NonNull;

public class TranslationKeyGenerator {
    final String modId;

    public TranslationKeyGenerator(final String modId) {
        this.modId = modId;
    }

    public String generateKey(final String name, final @NonNull TranslationKeyType keyType) {
        return keyType.getKey(modId, name);
    }
}