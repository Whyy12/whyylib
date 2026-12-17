package dev.whyy.whyylib.client;

import com.mojang.datafixers.util.Pair;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class ComponentHelper {
    private  ComponentHelper() {}

    public static MutableComponent substring(Component source, int start, int end) {
        if (start < 0 || end < start) {
            throw new IndexOutOfBoundsException("Invalid range: [" + start + ", " + end + ")");
        }

        MutableComponent result = Component.empty();
        int[] cursor = {0};

        source.visit((FormattedText.StyledContentConsumer<Void>) (style, text) -> {
            int chunkStart = cursor[0];
            int chunkEnd = chunkStart + text.length();
            cursor[0] = chunkEnd;

            if (chunkEnd <= start) {
                return Optional.empty();
            }

            if (chunkStart >= end) {
                return Optional.of(null);
            }

            int localStart = Math.max(0, start - chunkStart);
            int localEnd = Math.min(text.length(), end - chunkStart);

            if (localStart < localEnd) {
                result.append(Component.literal(text.substring(localStart, localEnd)).withStyle(style));
            }

            return Optional.empty();
        }, Style.EMPTY);

        return result;
    }

    public static MutableComponent substring(Component source, int start) {
        return substring(source, start, Integer.MAX_VALUE);
    }

    public static Pair<MutableComponent, MutableComponent> splitAt(Component source, int index) {
        MutableComponent left = substring(source, 0, index);
        MutableComponent right = substring(source, index);
        return Pair.of(left, right);
    }

    public static MutableComponent insert(Component target, int index, Component insertion) {
        Pair<MutableComponent, MutableComponent> pair = splitAt(target, index);
        return pair.getFirst().append(insertion).append(pair.getSecond());
    }

    public static MutableComponent replace(Component source, String target, Component replacement) {
        int index = source.getString().indexOf(target);

        MutableComponent left =  substring(source, 0, index);
        MutableComponent right = substring(source, index + target.length());

        return left.append(replacement).append(right);
    }

    public static MutableComponent truncate(Component source, int maxLength, Component ellipsis) {
        if (source.getString().length() > maxLength) {
            return substring(source, 0, maxLength - ellipsis.getString().length()).append(ellipsis);
        } else {
            return (MutableComponent) source;
        }
    }

    public static MutableComponent trim(Component source) {
        String text = source.getString();
        int first = 0;
        while (first < text.length() && Character.isWhitespace(text.charAt(first))) {
            first++;
        }

        int end = text.length();
        while (end > first && Character.isWhitespace(text.charAt(end - 1))) {
            end--;
        }

        return substring(source, first, end);
    }

    public static List<MutableComponent> lines(Component source) {
        List<MutableComponent> lines = new ArrayList<>();
        String text = source.getString();
        int start = 0;
        int index = text.indexOf('\n');

        while (index >= 0) {
            lines.add(substring(source, start, index));
            start = index + 1;
            index = text.indexOf('\n', start);
        }

        lines.add(substring(source, start, text.length()));
        return lines;
    }
}
