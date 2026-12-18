package dev.whyy.test.client.translation;

import dev.whyy.whyylib.client.translation.TranslationKeyType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class TranslationKeyTypeTest {

    @ParameterizedTest
    @CsvSource({
        "block,       dirt,        block.mymod.dirt",
        "item,        ruby,        item.mymod.ruby",
        "entity,      zombie,      entity.mymod.zombie",
        "effect,      speed,       effect.mymod.speed",
        "enchantment, sharp,       enchantment.mymod.sharp",
        "biome,       forest,      biome.mymod.forest",
        "trim_pattern, coast,      trim_pattern.mymod.coast",
        "key,         forward,     key.mymod.forward",
        "key_categories, movement, key.categories.mymod.movement",
        "advancement, root,        advancement.mymod.root",
        "command,     fly,         commands.mymod.fly",
        "subtitles,   footsteps,   subtitles.mymod.footsteps",
        "death,       lava,        death.mymod.lava",
        "death_attack, poison,     death.attack.mymod.poison",
        "item_group,  building,    itemGroup.mymod.building",
        "container,   chest,       container.mymod.chest"
    })
    @DisplayName("Standard key should format correctly")
    public void testTranslationKeyType(String typeName, String name, String expected) {
        try {
            TranslationKeyType type = (TranslationKeyType) TranslationKeyType.class.getField(typeName.toUpperCase()).get(null);
            Assertions.assertEquals(expected, type.getKey("mymod", name), "key should be formatted as: " + expected);
        } catch (Exception e) {
            Assertions.fail("Unknown translation key type: " + typeName);
        }
    }
}