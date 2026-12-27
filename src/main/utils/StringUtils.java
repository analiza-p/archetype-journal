package utils;

public final class StringUtils {
    private StringUtils() {}

    public static String toSlug(String input) {
        if (input == null || input.isBlank()) {
            return "";
        }
        return input.trim()
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "") // removes punctuation
                .replaceAll("\\s+", "-");        // turns spaces into -
    }
}