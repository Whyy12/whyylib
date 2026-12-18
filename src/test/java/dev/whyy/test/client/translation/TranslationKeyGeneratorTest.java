package dev.whyy.test.client.translation;

import dev.whyy.whyylib.client.translation.TranslationKeyGenerator;
import dev.whyy.whyylib.client.translation.TranslationKeyType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class TranslationKeyGeneratorTest {

    @ParameterizedTest
    @CsvSource({
            "test.{modid}.{name}, testname, test.mymod.testname"
    })
    @DisplayName("Key generator should generated formatted keys correctly")
    public void testGenerateKey(String format, String name, String expected) {
        TranslationKeyGenerator keyGenerator = new TranslationKeyGenerator("mymod");
        TranslationKeyType keyType = new TranslationKeyType(format);

        Assertions.assertEquals(expected, keyGenerator.generateKey(name, keyType), "Key generated should of generated: " + expected);
    }
}
