package dev.whyy.whyylib.client.translation;

public class TranslationKeyType {
    public static final TranslationKeyType BLOCK = new TranslationKeyType("block.{modid}.{name}");
    public static final TranslationKeyType ITEM = new TranslationKeyType("item.{modid}.{name}");
    public static final TranslationKeyType ENTITY = new TranslationKeyType("entity.{modid}.{name}");
    public static final TranslationKeyType EFFECT = new TranslationKeyType("effect.{modid}.{name}");
    public static final TranslationKeyType ENCHANTMENT = new TranslationKeyType("enchantment.{modid}.{name}");
    public static final TranslationKeyType BIOME = new TranslationKeyType("biome.{modid}.{name}");
    public static final TranslationKeyType TRIM_PATTERN = new TranslationKeyType("trim_pattern.{modid}.{name}");
    public static final TranslationKeyType CONTAINER = new TranslationKeyType("container.{modid}.{name}");
    public static final TranslationKeyType GUI = new TranslationKeyType("gui.{name}");
    public static final TranslationKeyType KEY = new TranslationKeyType("key.{modid}.{name}");
    public static final TranslationKeyType KEY_CATEGORIES = new TranslationKeyType("key.categories.{modid}.{name}");
    public static final TranslationKeyType ADVANCEMENT = new TranslationKeyType("advancement.{modid}.{name}");
    public static final TranslationKeyType COMMAND = new TranslationKeyType("commands.{modid}.{name}");
    public static final TranslationKeyType SUBTITLES = new TranslationKeyType("subtitles.{modid}.{name}");
    public static final TranslationKeyType DEATH = new TranslationKeyType("death.{modid}.{name}");
    public static final TranslationKeyType DEATH_ATTACK = new TranslationKeyType("death.attack.{modid}.{name}");
    public static final TranslationKeyType ITEM_GROUP = new TranslationKeyType("itemGroup.{modid}.{name}");

    private static final String MOD_ID_KEY = "{modid}";
    private static final String NAME_KEY = "{name}";

    private final String format;

    public TranslationKeyType(final String format) {
        this.format = format;
    }

    public String getKey(final String modId, final String name) {
        String result = format;

        if (result.contains(MOD_ID_KEY)) {
            result = result.replace(MOD_ID_KEY, modId);
        }

        if (result.contains(NAME_KEY)) {
            result = result.replace(NAME_KEY, name);
        }

        return result;
    }
}