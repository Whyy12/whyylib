package dev.whyy.test.client;

import com.mojang.datafixers.util.Pair;
import dev.whyy.whyylib.client.ComponentHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ComponentHelperTest {
    @Test
    void substringReturnsRequestedRangeAndPreservesStyle() {
        Component source = Component.literal("hello")
                .withStyle(ChatFormatting.RED)
                .append(Component.literal(" world").withStyle(ChatFormatting.BOLD));

        MutableComponent result = ComponentHelper.substring(source, 3, 8);

        assertEquals("lo wo", result.getString());
        assertEquals(
                source.getStyle().getColor(),
                result.getSiblings().get(0).getStyle().getColor());
        assertTrue(result.getSiblings().get(1).getStyle().isBold());
    }

    @Test
    void substringFromStartReturnsSuffix() {
        assertEquals("world", ComponentHelper.substring(Component.literal("hello world"), 6).getString());
    }

    @Test
    void substringRejectsInvalidRanges() {
        Component source = Component.literal("hello");

        assertThrows(IndexOutOfBoundsException.class, () -> ComponentHelper.substring(source, -1, 2));
        assertThrows(IndexOutOfBoundsException.class, () -> ComponentHelper.substring(source, 3, 2));
    }

    @Test
    void splitAtReturnsTextOnEachSide() {
        Pair<MutableComponent, MutableComponent> result =
                ComponentHelper.splitAt(Component.literal("hello"), 2);

        assertEquals("he", result.getFirst().getString());
        assertEquals("llo", result.getSecond().getString());
    }

    @Test
    void insertAddsComponentAtIndex() {
        MutableComponent result = ComponentHelper.insert(
                Component.literal("helo"),
                2,
                Component.literal("l"));

        assertEquals("hello", result.getString());
    }

    @Test
    void replaceReplacesFirstMatchingOccurrence() {
        MutableComponent result = ComponentHelper.replace(
                Component.literal("one two two"),
                "two",
                Component.literal("three"));

        assertEquals("one three two", result.getString());
    }

    @Test
    void truncateAddsEllipsisOnlyWhenNeeded() {
        assertEquals(
                "hel...",
                ComponentHelper.truncate(
                        Component.literal("hello world"),
                        6,
                        Component.literal("...")).getString());
        assertEquals(
                "hello",
                ComponentHelper.truncate(
                        Component.literal("hello"),
                        5,
                        Component.literal("...")).getString());
    }

    @Test
    void trimRemovesLeadingAndTrailingWhitespace() {
        assertEquals("hello", ComponentHelper.trim(Component.literal(" \t hello \n ")).getString());
    }

    @Test
    void linesSplitsTextWithoutNewlineCharacters() {
        List<MutableComponent> result = ComponentHelper.lines(Component.literal("one\ntwo\nthree"));

        assertEquals(List.of("one", "two", "three"), result.stream().map(Component::getString).toList());
    }

    @Test
    void linesPreservesEmptyTrailingLine() {
        List<MutableComponent> result = ComponentHelper.lines(Component.literal("one\n"));

        assertEquals(List.of("one", ""), result.stream().map(Component::getString).toList());
    }
}
