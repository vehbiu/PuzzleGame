package me.vehbi.puzzleGame.util;

import java.util.List;
import java.util.Objects;

public final class ArrayUtil {
    public static <T> T randomElement(List<T> list, T exclude) {
        T element = randomElement(list);
        while (Objects.equals(element, exclude)) {
            element = randomElement(list);
        }
        return element;
    }

    public static <T> T randomElement(List<T> list) {
        return list.get((int) (Math.random() * list.size()));
    }
}
