package utils;

public class TestDataContext {
    private static final ThreadLocal<String> timestamp = new ThreadLocal<>();

    public static void setTimestamp() {
        timestamp.set(String.valueOf(System.currentTimeMillis()));
    }

    public static String getTimestamp() {
        return timestamp.get();
    }

    public static void clear() {
        timestamp.remove();
    }
}
